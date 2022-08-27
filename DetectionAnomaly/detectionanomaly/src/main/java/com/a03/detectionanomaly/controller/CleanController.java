package com.a03.detectionanomaly.controller;

import com.a03.interfaceService.CleanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CleanController {
    @Autowired
    private CleanService cleanService;

    /**
     * 清空检测结果缓存
     */
    @RequestMapping("/clean")
    @ResponseBody
    public void clean() {
        cleanService.cleanDetectRedis();
    }
}
