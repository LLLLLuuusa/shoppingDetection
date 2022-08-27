package com.a03.detectionanomaly.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ViewController {
    /**
     * 展示主页面
     *
     * @param modelAndView
     * @return
     */
    @RequestMapping("/")
    @ResponseBody
    public ModelAndView mainPage(ModelAndView modelAndView) {
        modelAndView.setViewName("/index.html");
        return modelAndView;
    }

    /**
     * 展示主页面
     *
     * @param modelAndView
     * @return
     */
    @RequestMapping("/consolePage")
    @ResponseBody
    public ModelAndView consolePage(ModelAndView modelAndView) {
        modelAndView.setViewName("/pages/console.html");
        return modelAndView;
    }


    /**
     * 展示异常表页面
     *
     * @param modelAndView
     * @return
     */
    @RequestMapping("/errorPage")
    @ResponseBody
    public ModelAndView errorPage(ModelAndView modelAndView) {
        modelAndView.setViewName("/pages/error.html");
        return modelAndView;
    }

    /**
     * 展示检测页面
     *
     * @param modelAndView
     * @return
     */
    @RequestMapping("/detectPage")
    @ResponseBody
    public ModelAndView detectPage(ModelAndView modelAndView) {
        modelAndView.setViewName("/pages/error.html");
        return modelAndView;
    }

    /**
     * 展示上传页面
     *
     * @param modelAndView
     * @return
     */
    @RequestMapping("/uploadPage")
    @ResponseBody
    public ModelAndView uploadPage(ModelAndView modelAndView) {
        modelAndView.setViewName("/pages/upload.html");
        return modelAndView;
    }

}
