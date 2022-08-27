package com.a03.detectionanomaly.service;

import com.a03.entity.comerrortabelEntity;
import com.a03.entity.shoptabelEntity;
import com.a03.interfaceService.ComErrorService;
import com.a03.utils.ErrorUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ComErrorServiceImpl implements ComErrorService {
    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    public Map seletAllError(int fristPage, int lastPage) {
        //访问redis,若无数据读取文本
        List<comerrortabelEntity> list= null;
        Object AllNum = null;
        Map map =new HashMap<>();
        list = redisTemplate.opsForList().range("comErrorTabel",0,1);
        if (list==null || list.size()==0){
            String realPath = "mk/result/dic.txt";
            File realFile = new File(realPath);
            if (realFile.exists()) {
                //解析文本
                list = new ErrorUtils().parseErrorFile("mk/result/dic.txt");
                if (list==null ||list.size()==0){
                    map.put("count",0);
                    map.put("data",null);
                    return map;
                }
                redisTemplate.opsForList().rightPushAll("comErrorTabel",list);
                redisTemplate.opsForValue().set("comErrorNums",list.size());
            }else {
                map.put("count",0);
                map.put("data",null);
                return map;
            }

        }
        list=redisTemplate.opsForList().range("comErrorTabel", fristPage, lastPage);
        AllNum=redisTemplate.opsForValue().get("comErrorNums");

        if (AllNum==null){
            map.put("count",0);
        }else {
            int num = (int) AllNum;
            map.put("count",num);
        }
        map.put("data",list);


        return map;
    }
}
