package com.a03.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.a03.entity.commoditEntity;
import com.a03.entity.shopEntity;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;
import org.junit.jupiter.params.shadow.com.univocity.parsers.tsv.TsvParser;
import org.junit.jupiter.params.shadow.com.univocity.parsers.tsv.TsvParserSettings;

import java.io.*;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;

public class parserTsvData{
    //解析tsv
    public commoditEntity parserTsvCom(String data) {
        commoditEntity com=new commoditEntity();
        //System.out.println(data);
        //CSV格式文件为逗号分隔符文件，这里根据逗号切分
        String[] item=data.split("\t");
        //封装
//        System.out.println(item[0]);
        com.setDATE_MONTH(Integer.parseInt(item[0]));
        com.setITEM_ID(item[1]);
        com.setITEM_NAME(item[2]);
        com.setBRAND_ID(item[3]);
        com.setBRAND_NAME(item[4]);
        com.setITEM_PRICE(item[5]);
        com.setITEM_SALES_VOLUME(item[6]);
        com.setITEM_SALES_AMOUNT(item[7]);
        com.setCATE_NAME_LV1(item[8]);
        com.setCATE_NAME_LV2(item[9]);
        com.setCATE_NAME_LV3(item[10]);
        com.setCATE_NAME_LV4(item[11]);
        com.setCATE_NAME_LV5(item[12]);
        com.setITEM_FAV_NUM(item[13]);
        com.setTOTAL_EVAL_NUM(item[14]);
        com.setITEM_STOCK(item[15]);
        com.setITEM_DELIVERY_PLACE(item[16]);
        com.setITEM_PROD_PLACE(item[17]);
        com.setITEM_PARAM(item[18]);
        com.setUSER_ID(item[19]);
        com.setSHOP_NAME(item[20]);

        return com;
    }

    public shopEntity parserTsvShop(String data) {
        shopEntity shop=new shopEntity();
        //CSV格式文件为逗号分隔符文件，这里根据逗号切分
        String[] item=data.split("\t");
        shop.setDATE_MONTH(Integer.parseInt(item[0]));
        shop.setUSER_ID(item[1]);
        shop.setSHOP_NAME(item[2]);
        shop.setSHOP_SALES_VOLUME(item[3]);
        shop.setSHOP_SALES_AMOUNT(item[4]);


        return shop;
    }
}

