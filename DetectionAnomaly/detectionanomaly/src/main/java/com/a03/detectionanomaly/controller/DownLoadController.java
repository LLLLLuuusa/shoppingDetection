package com.a03.detectionanomaly.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;

@Controller
public class DownLoadController {

    /**
     * 上传路径
     */
    @Value("${upload_path}")
    private String uploadPath;

    /**
     * 文件下载
     * @param response HttpServletResponse
     */
    @GetMapping("/downloadFile")
    @ResponseBody
    public void downLoadFile(HttpServletResponse response) {
        File file = new File(uploadPath + File.separator + "result" + File.separator + "dic.txt");
        if (file.exists()) {
            InputStream is = null;
            OutputStream os = null;
            try {
                response.reset();
                response.setContentType("application/msexcel;charset=UTF-8");
                // 设置强制下载不打开
                response.setContentType("application/force-download");
                //设置下载文件名
                response.setCharacterEncoding("UTF-8");
                String fileName = URLEncoder.encode("异常数据.txt","UTF-8");
                response.addHeader("Content-Disposition", "attachment;filename=" + fileName);
                response.addHeader("Content-Length", "" + file.length());
                //定义输入输出流
                os = new BufferedOutputStream(response.getOutputStream());
                is = new BufferedInputStream(new FileInputStream(file));
                byte[] buffer = new byte[1024];
                int len;
                while ((len = is.read(buffer)) > 0) {
                    os.write(buffer, 0, len);
                    os.flush();
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    is.close();
                    os.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.gc();
                //log.info("文件下载成功——文件名：" + fileName);
            }
        }
    }
}
