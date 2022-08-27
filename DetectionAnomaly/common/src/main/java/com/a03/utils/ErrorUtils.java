package com.a03.utils;

import com.a03.entity.comerrortabelEntity;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/***
 * 异常检测工具类
 */
public class ErrorUtils {
    /***
     * 解析异常文件
     */
    public List<comerrortabelEntity> parseErrorFile(String filePath){
        List<comerrortabelEntity> list = new ArrayList<>();
        LineIterator it = null;
        try {
            it = FileUtils.lineIterator(new File(filePath),"GBK");

            while(it.hasNext()){
                //获取整行数据,并切分
                String[] data = it.nextLine().split(",");
                comerrortabelEntity commoditEntity = new comerrortabelEntity();
                commoditEntity.setITEM_ID(data[0]);
                commoditEntity.setITEM_NAME(data[1]);
                commoditEntity.setDATE_MONTH(data[2]);
                commoditEntity.setITEM_PRICE(data[3]);
                commoditEntity.setITEM_SALES_VOLUME(data[4]);
                commoditEntity.setITEM_FAV_NUM(data[5]);
                commoditEntity.setTOTAL_EVAL_NUM(data[6]);
                commoditEntity.setITEM_STOCK(data[7]);
                commoditEntity.setERROR_STATUS(data[8]);

                list.add(commoditEntity);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                it.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    /***
     * 统计各个异常数目
     */
    public List<Long> countErrorNums(List<comerrortabelEntity> list){
        System.out.println("导致0,2的原因可能是这个统计各个异常数目这块");
        System.out.println(list.size());
        List<Long> nums = new ArrayList<>();
        long priceNums = 0;
        long scaleNums = 0;
        for (comerrortabelEntity comerrortabelEntity:list) {
            if(comerrortabelEntity.getERROR_STATUS().equals("标价异常")){
                priceNums++;
            }else{
                scaleNums++;
            }
        }
        nums.add(priceNums);
        nums.add(scaleNums);
        return nums;
    }

    /***
     * 统计异常百分比
     */
    public float countPercent(long Allnums,long ErrorNums){
        float percent = ((float)(ErrorNums)/Allnums)*100;
        return (float)(Math.round(percent*100))/100;
    }

    public static void main(String[] args) {
        List<comerrortabelEntity> list = new ErrorUtils().parseErrorFile("mk/result/dic.txt");
//        for (String[] datas:list) {
//            System.out.println(Arrays.toString(datas));
//        }
        List<Long> nums = new ErrorUtils().countErrorNums(list);
        long priceNums = nums.get(0);
        long scaleNums = nums.get(1);

        long Allnums = 347550;
        float priceErrorPercent = new ErrorUtils().countPercent(Allnums,priceNums);
        System.out.println(priceErrorPercent);

    }
}
