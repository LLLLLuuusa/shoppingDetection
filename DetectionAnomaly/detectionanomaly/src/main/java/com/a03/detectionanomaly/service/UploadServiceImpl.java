package com.a03.detectionanomaly.service;

import com.a03.entity.commoditEntity;
import com.a03.entity.shopEntity;
import com.a03.interfaceService.UploadService;
import com.a03.utils.parserTsvData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CountDownLatch;

@Service
//@Transactional
public class UploadServiceImpl implements UploadService {
//    private  CountDownLatch countDownLatch;
    @Autowired
    private RedisTemplate redisTemplate;


    @Override
    public void chunkInsertData(CountDownLatch countDownLatch, int i, List<String> chunk) {

    }

    @Override
    public void chunkInsertShop(CountDownLatch countDownLatch, int i, List<String> chunk) {

    }
}
