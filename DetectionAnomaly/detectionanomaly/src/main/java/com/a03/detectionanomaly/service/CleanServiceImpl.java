package com.a03.detectionanomaly.service;

import com.a03.interfaceService.CleanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class CleanServiceImpl implements CleanService {
    @Autowired
    private RedisTemplate redisTemplate;

    /***
     * 清除检测结果的缓存
     * 删除、上传新文件、重新检测时执行
     */
    @Override
    public void cleanDetectRedis() {
        //清空检测结果表
        redisTemplate.delete("comErrorTabel");
        //清空异常数目
        redisTemplate.delete("comErrorNums");
        redisTemplate.delete("priceNums");
        redisTemplate.delete("scaleNums");
        System.out.println("检测缓存已清除,请重新检测文件");
    }

    /***
     * 清除检测结果的缓存
     * 删除、上传新文件时执行
     */
    @Override
    public void cleanUploadRedis() {
        //清空数目
        redisTemplate.delete("data");
        redisTemplate.delete("shop");
        //清空文件数目
        redisTemplate.delete("comNum");
        redisTemplate.delete("shopNum");
        System.out.println("文件缓存已清除,请重新进入控制台");
    }
}
