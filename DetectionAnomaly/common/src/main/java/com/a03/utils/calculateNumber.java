package com.a03.utils;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.LineIterator;

import java.io.File;
import java.io.IOException;

public class calculateNumber {

    /***
     * 计算总共上传多少数目
     * @return
     */
    public long AllNums(String filePath){
        long count=0;
        File dataDirectory = new File(filePath);
        File[] datafiles = dataDirectory.listFiles();
        try {
            for (File file:datafiles) {
                LineIterator it = FileUtils.lineIterator(file, "GBK");
                it.nextLine();//去掉表头
                while (it.hasNext()){
                    it.next();
                    count++;
                }
            }

        }catch (IOException e) {
            e.printStackTrace();
        }
        return count;
    }

}
