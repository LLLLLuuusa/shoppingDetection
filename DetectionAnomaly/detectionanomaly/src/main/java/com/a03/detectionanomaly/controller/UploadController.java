package com.a03.detectionanomaly.controller;

import com.a03.entity.CountDownLatchEntity;
import com.a03.entity.FileEntity;
import com.a03.interfaceService.CleanService;
import com.a03.interfaceService.UploadService;
import com.a03.utils.client;
import com.a03.utils.split;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
public class UploadController {
    @Autowired
    private CleanService cleanService;

    /**
     * 上传路径
     */
    @Value("${upload_path}")
    private String uploadPath;

    /**
     * 访问地址
     */
    @Value("${address}")
    private String address;

    /**
     * 端口号
     */
    @Value("${server.port}")
    private String port;

    /**
     * 合并文件
     *
     * @param guid
     * @param fileName
     */
    @PostMapping("/combine")
    @ResponseBody
    public void combineBlock(String guid, String fileName,String type) {
        //分片文件临时目录
        File tempPath = new File(uploadPath + File.separator + "temp" + File.separator + guid);
        System.out.println("准备上传到这里:"+uploadPath + File.separator + type + File.separator + fileName);
        //删除重复文件

        //真实上传路径
        //File realPath = new File(uploadPath + File.separator + type);
        File realFile = new File(uploadPath + File.separator + type + File.separator + fileName);
        if (realFile.exists()) {
            System.gc();
            realFile.delete();
        }

        FileOutputStream os = null;// 文件追加写入
        FileChannel fcin = null;
        FileChannel fcout = null;
        try {
            //log.info("合并文件——开始 [ 文件名称：" + fileName + " ，MD5值：" + guid + " ]");
            os = new FileOutputStream(realFile, true);
            fcout = os.getChannel();
            if (tempPath.exists()) {
                //获取临时目录下的所有文件
                File[] tempFiles = tempPath.listFiles();
                //按名称排序
                Arrays.sort(tempFiles, (o1, o2) -> {
                    if (Integer.parseInt(o1.getName()) < Integer.parseInt(o2.getName())) {
                        return -1;
                    }
                    if (Integer.parseInt(o1.getName()) == Integer.parseInt(o2.getName())) {
                        return 0;
                    }
                    return 1;
                });
                //每次读取10MB大小，字节读取
                //byte[] byt = new byte[10 * 1024 * 1024];
                //int len;
                //设置缓冲区为10MB
                ByteBuffer buffer = ByteBuffer.allocate(10 * 1024 * 1024);
                for (int i = 0; i < tempFiles.length; i++) {
                    FileInputStream fis = new FileInputStream(tempFiles[i]);
                    fcin = fis.getChannel();
                    if (fcin.read(buffer) != -1) {
                        buffer.flip();
                        while (buffer.hasRemaining()) {
                            fcout.write(buffer);
                        }
                    }
                    buffer.clear();
                    fis.close();
                    //删除分片
                    tempFiles[i].delete();
                }
                os.close();
                //删除临时目录
                if (tempPath.isDirectory() && tempPath.exists()) {
                    System.gc(); // 回收资源

                    tempPath.delete();
                }
                //上传至py服务端
                new client();
                client.sendFile(uploadPath + File.separator + type + File.separator + fileName);
                //log.info("文件合并——结束 [ 文件名称：" + fileName + " ，MD5值：" + guid + " ]");
            }
        } catch (Exception e) {
            //log.error("文件合并——失败 " + e.getMessage());
        }

        //文件成功上传,清空缓存
        cleanService.cleanUploadRedis();
        cleanService.cleanDetectRedis();
        //清除检测文件
        String realPath = uploadPath + File.separator + "result" + File.separator + "dic.txt";
        realFile = new File(realPath);
        if (realFile.exists()) {
            System.gc();
            realFile.delete();
        }

    }

    /**
     * 查看当前分片是否上传
     *
     * @param request
     * @param response
     */
    @PostMapping("checkblock")
    @ResponseBody
    public void checkMd5(HttpServletRequest request, HttpServletResponse response) {
        //当前分片
        String chunk = request.getParameter("chunk");
        //分片大小
        String chunkSize = request.getParameter("chunkSize");
        //当前文件的MD5值
        String guid = request.getParameter("guid");
        //分片上传路径
        String tempPath = uploadPath + File.separator + "temp";
        File checkFile = new File(tempPath + File.separator + guid + File.separator + chunk);
        response.setContentType("text/html;charset=utf-8");
        try {
            //如果当前分片存在，并且长度等于上传的大小
            if (checkFile.exists() && checkFile.length() == Integer.parseInt(chunkSize)) {
                response.getWriter().write("{\"ifExist\":1}");
            } else {
                response.getWriter().write("{\"ifExist\":0}");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * 上传分片
     *
     * @param file
     * @param chunk
     * @param guid
     * @throws IOException
     */
    @PostMapping("save")
    @ResponseBody
    public void upload(@RequestParam MultipartFile file, Integer chunk, String guid){
        String filePath = uploadPath + File.separator + "temp" + File.separator + guid;
        File tempfile = new File(filePath);
        if (!tempfile.exists()) {
            tempfile.mkdirs();
        }
        RandomAccessFile raFile = null;
        BufferedInputStream inputStream = null;
        if (chunk == null) {
            chunk = 0;
        }
        try {
            File dirFile = new File(filePath, String.valueOf(chunk));
            //以读写的方式打开目标文件
            raFile = new RandomAccessFile(dirFile, "rw");
            raFile.seek(raFile.length());
            inputStream = new BufferedInputStream(file.getInputStream());
            byte[] buf = new byte[1024];
            int length = 0;
            while ((length = inputStream.read(buf)) != -1) {
                raFile.write(buf, 0, length);
            }
        } catch (EOFException e){
            System.out.println("数据暂停上传");
        } catch (Exception e) {
            try {

                throw new IOException(e.getMessage());
            } catch (IOException ioException) {
                System.out.println("数据暂停上传2");
                ioException.printStackTrace();
            }
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();

                } catch (IOException e) {
                    System.out.println("数据暂停上传3");
                    e.printStackTrace();
                }
            }
            if (raFile != null) {
                try {
                    raFile.close();
                } catch (IOException e) {
                    System.out.println("数据暂停上传4");
                    e.printStackTrace();
                }
            }

        }
    }

    /**
     * 查询上传目录下的全部文件
     *
     * @return
     */
    @GetMapping("/getFiles")
    @ResponseBody
    public Map getFiles() {
        Map map = new HashMap();
        String shopUploadPath = uploadPath + File.separator + "shop";
        String dataUploadPath = uploadPath + File.separator + "data";
        File shopDirectory = new File(shopUploadPath);
        File dataDirectory = new File(dataUploadPath);
        File[] shopfiles = shopDirectory.listFiles();
        File[] datafiles = dataDirectory.listFiles();
        List<FileEntity> fileList = new ArrayList<>();
        if (null != shopfiles && shopfiles.length > 0) {
            for (File file : shopfiles) {
                //获取文件大小
                String fileSize="";
                double fileSizeNum=(double)Math.round(file.length() / 1024.);
                fileSize=fileSizeNum+"KB";
                if(fileSizeNum>=1024){
                    fileSizeNum=(double)Math.round(fileSizeNum/ 1024*10)/10;
                    fileSize=fileSizeNum+"MB";
                }
                if(fileSizeNum>=1024){
                    fileSizeNum=(double)Math.round(fileSizeNum/ 1024*10)/10;
                    fileSize=fileSizeNum+"GB";
                }
                fileList.add(new FileEntity(file.getName(), getDate(file.lastModified()),
                        "店铺数据",
                        fileSize, address + ":" + port + "/file/" + file.getName()));
            }
        }
        if (null != datafiles && datafiles.length > 0) {
            for (File file : datafiles) {
                //获取文件大小
                String fileSize="";
                double fileSizeNum= Math.round(file.length() / 1024.);
                fileSize=fileSizeNum+"KB";
                if(fileSizeNum>=1024){
                    fileSizeNum=(double)Math.round(fileSizeNum/ 1024*10)/10;
                    fileSize=fileSizeNum+"MB";
                }
                if(fileSizeNum>=1024){
                    fileSizeNum=(double)Math.round(fileSizeNum/ 1024*10)/10;
                    fileSize=fileSizeNum+"GB";
                }
                fileList.add(new FileEntity(file.getName(), getDate(file.lastModified()),
                        "商品数据",
                        fileSize, address + ":" + port + "/file/" + file.getName()));
            }
        }
        map.put("fileList", fileList);
        System.gc();
        return map;

    }

    /**
     * 删除文件
     *
     * @param fileName
     * @return
     */
    @GetMapping("/delFile")
    @ResponseBody
    public void delFile(String fileType,String fileName) {
        String realPath = "";
        if(fileType.equals("店铺数据")){
            realPath = uploadPath + File.separator + "shop" + File.separator + fileName;
            File realFile = new File(realPath);
            if (realFile.exists()) {
                System.gc();
                System.out.println("准备删除文件:"+realPath);
                Boolean t=realFile.delete();
                System.out.println(t);
                System.out.println("删除成功");
            }

        }else if(fileType.equals("商品数据")){
            realPath = uploadPath + File.separator + "data" + File.separator + fileName;
            File realFile = new File(realPath);
            if (realFile.exists()) {
                System.gc();
                System.out.println("准备删除文件:"+realPath);
                Boolean t=realFile.delete();
                System.out.println(t);
                System.out.println("删除成功");
            }
        }
        //清除缓存
        cleanService.cleanUploadRedis();
        cleanService.cleanDetectRedis();
        //清除检测文件
        realPath = uploadPath + File.separator + "result" + File.separator + "dic.txt";
        File realFile = new File(realPath);
        if (realFile.exists()) {
            System.gc();
            realFile.delete();
        }
    }

    /**
     * Long 转 Date
     *
     * @param time
     * @return
     */
    private String getDate(Long time) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        Date date = new Date(time);
        return sdf.format(date);
    }


}
