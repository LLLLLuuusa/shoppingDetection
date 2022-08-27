package com.a03.entity;

import java.io.Serializable;

public class statusEntity implements Serializable {
    /***
     * 总商品数
     */
    private long allCommodits;

    /***
     * 总商品文件数
     */
    private int allCommoditFiles;

    /***
     * 总店铺数
     */
    private long allShops;

    /***
     * 总店铺文件数
     */
    private int allShopFiles;

    /***
     * 正常数据数
     */
    private long normalDatas;

    /***
     * 异常数据数
     */
    private long errorDatas;

    /***
     * 价格异常数
     */
    private long priceErrorDatas;

    /***
     * 销量异常数
     */
    private long scaleErrorDatas;

    /***
     * 正常数据占比
     */
    private float normalDatasPercent;

    /***
     * 异常数据占比
     */
    private float errorDatasPercent;

    /***
     * 价格异常数据占比
     */
    private float priceErrorDatasPercent;

    /***
     * 销量异常数据占比
     */
    private float scaleErrorDatasPercent;

    public long getAllCommodits() {
        return allCommodits;
    }

    public void setAllCommodits(long allCommodits) {
        this.allCommodits = allCommodits;
    }

    public int getAllCommoditFiles() {
        return allCommoditFiles;
    }

    public void setAllCommoditFiles(int allCommoditFiles) {
        this.allCommoditFiles = allCommoditFiles;
    }

    public long getAllShops() {
        return allShops;
    }

    public void setAllShops(long allShops) {
        this.allShops = allShops;
    }

    public int getAllShopFiles() {
        return allShopFiles;
    }

    public void setAllShopFiles(int allShopFiles) {
        this.allShopFiles = allShopFiles;
    }

    public long getNormalDatas() {
        return normalDatas;
    }

    public void setNormalDatas(long normalDatas) {
        this.normalDatas = normalDatas;
    }

    public long getErrorDatas() {
        return errorDatas;
    }

    public void setErrorDatas(long errorDatas) {
        this.errorDatas = errorDatas;
    }

    public long getPriceErrorDatas() {
        return priceErrorDatas;
    }

    public void setPriceErrorDatas(long priceErrorDatas) {
        this.priceErrorDatas = priceErrorDatas;
    }

    public long getScaleErrorDatas() {
        return scaleErrorDatas;
    }

    public void setScaleErrorDatas(long scaleErrorDatas) {
        this.scaleErrorDatas = scaleErrorDatas;
    }

    public float getNormalDatasPercent() {
        return normalDatasPercent;
    }

    public void setNormalDatasPercent(float normalDatasPercent) {
        this.normalDatasPercent = normalDatasPercent;
    }

    public float getErrorDatasPercent() {
        return errorDatasPercent;
    }

    public void setErrorDatasPercent(float errorDatasPercent) {
        this.errorDatasPercent = errorDatasPercent;
    }

    public float getPriceErrorDatasPercent() {
        return priceErrorDatasPercent;
    }

    public void setPriceErrorDatasPercent(float priceErrorDatasPercent) {
        this.priceErrorDatasPercent = priceErrorDatasPercent;
    }

    public float getScaleErrorDatasPercent() {
        return scaleErrorDatasPercent;
    }

    public void setScaleErrorDatasPercent(float scaleErrorDatasPercent) {
        this.scaleErrorDatasPercent = scaleErrorDatasPercent;
    }

    @Override
    public String toString() {
        return "statusEntity{" +
                "allCommodits=" + allCommodits +
                ", allCommoditFiles=" + allCommoditFiles +
                ", allShops=" + allShops +
                ", allShopFiles=" + allShopFiles +
                ", normalDatas=" + normalDatas +
                ", errorDatas=" + errorDatas +
                ", priceErrorDatas=" + priceErrorDatas +
                ", scaleErrorDatas=" + scaleErrorDatas +
                ", normalDatasPercent=" + normalDatasPercent +
                ", errorDatasPercent=" + errorDatasPercent +
                ", priceErrorDatasPercent=" + priceErrorDatasPercent +
                ", scaleErrorDatasPercent=" + scaleErrorDatasPercent +
                '}';
    }
}
