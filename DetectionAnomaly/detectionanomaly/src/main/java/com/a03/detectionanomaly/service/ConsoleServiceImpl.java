package com.a03.detectionanomaly.service;

import com.a03.entity.comerrortabelEntity;
import com.a03.entity.statusEntity;
import com.a03.interfaceService.ConsoleService;
import com.a03.utils.ErrorUtils;
import com.a03.utils.calculateNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class ConsoleServiceImpl implements ConsoleService {
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 上传路径
     */
    @Value("${upload_path}")
    private String uploadPath;

    /***
     * 检查mk目录下有多少对应的文件
     * @param status
     * @return
     */
    @Override
    public statusEntity findFiles(statusEntity status) {
        //检查'mk/shop/*'有多少文件
        File shopFile = new File(uploadPath + File.separator + "shop");
        File[] shopfiles = shopFile.listFiles();
        status.setAllShopFiles(shopfiles.length);

        //检查'mk/data/*'有多少文件
        File dataFile = new File(uploadPath + File.separator + "data");
        File[] datafiles = dataFile.listFiles();
        status.setAllCommoditFiles(datafiles.length);
        return status;
    }

    /***
     * 查询各个商品文件和店铺文件含有多少数目数据
     * @param status
     * @return
     */
    @Override
    public statusEntity findNums(statusEntity status) {
        //先访问redis
        Object comNum= redisTemplate.opsForValue().get("comNum");
        Object shopNum= redisTemplate.opsForValue().get("shopNum");
        //redis没有相关数据,查询数据库
        if(comNum==null){
            //执行查询商品数目的实现类
            comNum=new calculateNumber().AllNums(uploadPath + File.separator + "data");
            redisTemplate.opsForValue().set("comNum",comNum);
        }
        if(shopNum==null){
            //执行查询店铺数目的实现类
            shopNum=new calculateNumber().AllNums(uploadPath + File.separator + "shop");
            redisTemplate.opsForValue().set("shopNum",shopNum);
        }
        status.setAllCommodits(Long.parseLong(comNum+""));
        status.setAllShops(Long.parseLong(shopNum+""));
        return status;
    }

    /***
     * 查找异常数目
     * @param statusEntity
     * @return
     */
    @Override
    public statusEntity findErrorNums(statusEntity statusEntity) {
        List<comerrortabelEntity> list= null;
        int errorNums = 0;

        //1.判断是否上传过数据，若没有则直接不返回检测结果
        if(statusEntity.getAllCommodits()==0||statusEntity.getAllShops()==0){//如果没有上传数据,页直接返回
            return statusEntity;
        }
        //2.已经上传过数据，通过检测redis是否有数据判断是否已获取过检测结果

        list = redisTemplate.opsForList().range("comErrorTabel",0,1);
        if (list==null || list.size()==0){
            //3.若没有获取过检测结果，判断是否有dic.txt文件来判断是否有检测过，若没有则代表没有检测过，返回空数据
            String realPath = uploadPath + File.separator + "result" + File.separator + "dic.txt";
            File realFile = new File(realPath);
            if (realFile.exists()) {
                //有dic文件，代表检测过，解析文本，获取结果
                list = new ErrorUtils().parseErrorFile("mk/result/dic.txt");
                if(list==null||list.size()==0){
                    return statusEntity;
                }
                redisTemplate.opsForList().rightPushAll("comErrorTabel",list);
                redisTemplate.opsForValue().set("comErrorNums",list.size());
            }else{
                //没有检测过，返回空数据
                return statusEntity;
            }


        }else {
            list = redisTemplate.opsForList().range("comErrorTabel",0,-1);
        }
        //若有数据,则获取异常数目
        errorNums=(int)redisTemplate.opsForValue().get("comErrorNums");
        //获取标价异常和销量异常
        Object priceNums = redisTemplate.opsForValue().get("priceNums");
        Object scaleNums = redisTemplate.opsForValue().get("scaleNums");
        System.out.println("p"+priceNums);
        System.out.println("s"+scaleNums);
        if(priceNums==null && scaleNums==null){
            List<Long> nums = new ErrorUtils().countErrorNums(list);
            priceNums = nums.get(0);
            scaleNums = nums.get(1);
            redisTemplate.opsForValue().set("priceNums",priceNums);
            redisTemplate.opsForValue().set("scaleNums",scaleNums);
        }


        //封装数据
        statusEntity.setNormalDatas(statusEntity.getAllCommodits()-errorNums);
        statusEntity.setErrorDatas(errorNums);

        statusEntity.setPriceErrorDatas((long)priceNums);
        statusEntity.setScaleErrorDatas((long)scaleNums);
        statusEntity.setNormalDatasPercent(new ErrorUtils().countPercent(statusEntity.getAllCommodits(),statusEntity.getNormalDatas()));
        statusEntity.setErrorDatasPercent(new ErrorUtils().countPercent(statusEntity.getAllCommodits(),errorNums));
        statusEntity.setPriceErrorDatasPercent(new ErrorUtils().countPercent(statusEntity.getAllCommodits(),(long)priceNums));
        statusEntity.setScaleErrorDatasPercent(new ErrorUtils().countPercent(statusEntity.getAllCommodits(),(long)scaleNums));

        return statusEntity;
    }

    /***
     * 查找占比
     * @param statusEntity
     * @return
     */
    @Override
    public statusEntity findPercent(statusEntity statusEntity) {
        return null;
    }
}
