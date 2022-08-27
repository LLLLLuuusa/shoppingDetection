package com.a03.detectionanomaly.controller;

import com.a03.entity.statusEntity;
import com.a03.interfaceService.ConsoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ConsoleController {
    @Autowired
    ConsoleService consoleService;

    /***
     * 获取上传情况
     */
    @GetMapping("/getStatus")
    @ResponseBody
    public statusEntity getStatus(){
        System.out.println("执行获取状态");
        statusEntity status = new statusEntity();

        //查询文件数
        status=consoleService.findFiles(status);

        //查询数目
        status=consoleService.findNums(status);

        //查询异常
        status=consoleService.findErrorNums(status);

        System.out.println(status);

        return status;
    }



}
