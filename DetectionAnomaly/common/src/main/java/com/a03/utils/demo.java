package com.a03.utils;

import com.a03.entity.commoditEntity;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;

public class demo {
    public static void main(String[] args) {
        String str="2.20954E+12";
        long num2=(long)(2.20954*(Math.pow(10,12)));
//        long num=Long.parseLong(str);
        System.out.println(num2);
    }
}
