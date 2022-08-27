package com.a03.detectionanomaly.controller;

import com.a03.interfaceService.ComErrorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@Controller
public class ComErrorController {
    @Autowired
    private ComErrorService comErrorService;

    /**
     * 将文件上传至数据库
     *
     * @return
     */
    @GetMapping(value = "/getError", produces = {"application/json;charset=UTF-8"})
    @ResponseBody
    public Map upload(int page, int limit){
        int fristPage=(page-1)*limit;
        int lastPage=(page*limit)-1;

        Map map = comErrorService.seletAllError(fristPage,lastPage);


        map.put("code", 0);
        map.put("msg", "操作成功");
        map.put("count", map.get("count"));
        map.put("data", map.get("data"));//最最最关键的代码，layui的table会自动获取并显示该数据集

        return map;
    }
}
