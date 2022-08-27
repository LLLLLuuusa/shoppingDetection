package com.a03.detectionanomaly.controller;

import com.a03.interfaceService.DetectService;
import com.a03.utils.client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@Controller
public class DetectController {
    /**
     * 上传路径
     */
    @Value("${upload_path}")
    private String uploadPath;


    /**
     * 将文件上传至数据库
     *
     * @return
     */
    @GetMapping("/detect")
    @ResponseBody
    public Map detect(){
        Map map = new HashMap();
        try {
            System.out.println("执行检测的工具类");
            //先检测data目录有多少个文件
            String dataUploadPath = uploadPath + File.separator + "data";
            File dataDirectory = new File(dataUploadPath);
            File[] datafiles = dataDirectory.listFiles();
            new client();
            for (File file:datafiles) {
                //向py服务端请求执行
                client.runPyPredict(file.getName());
            }
            System.out.println("检测成功");


            map.put("status","检测成功");
        }catch (Exception e){
            map.put("status","检测失败");
        }


        return map;
    }
}
