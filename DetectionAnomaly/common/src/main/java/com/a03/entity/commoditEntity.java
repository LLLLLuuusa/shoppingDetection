package com.a03.entity;

import java.io.Serializable;

public class commoditEntity implements Serializable {
    /**
     * 月份
     */
    private int DATE_MONTH;
    /**
     * 商品id
     */
    private String ITEM_ID;
    /**
     * 商品名称
     */
    private String ITEM_NAME;
    /**
     * 品牌id
     */
    private String BRAND_ID;
    /**
     * 品牌名称
     */
    private String BRAND_NAME;
    /**
     * 商品价格
     */
    private String ITEM_PRICE;
    /**
     * 商品月销量
     */
    private String ITEM_SALES_VOLUME;
    /**
     * 商品月销售额
     */
    private String ITEM_SALES_AMOUNT;
    /**
     * 一级类目
     */
    private String CATE_NAME_LV1;
    /**
     * 二级类目
     */
    private String CATE_NAME_LV2;
    /**
     * 三级类目
     */
    private String CATE_NAME_LV3;
    /**
     * 四级类目
     */
    private String CATE_NAME_LV4;
    /**
     * 五级类目
     */
    private String CATE_NAME_LV5;
    /**
     * 收藏数
     */
    private String ITEM_FAV_NUM;
    /**
     * 评论数
     */
    private String TOTAL_EVAL_NUM;
    /**
     * 库存
     */
    private String ITEM_STOCK;
    /**
     * 发货地
     */
    private String ITEM_DELIVERY_PLACE;
    /**
     * 产地
     */
    private String ITEM_PROD_PLACE;
    /**
     * 参数
     */
    private String ITEM_PARAM;
    /**
     * 店铺id
     */
    private String USER_ID;
    /**
     * 店铺名称
     */
    private String SHOP_NAME;


    public int getDATE_MONTH() {
        return DATE_MONTH;
    }

    public void setDATE_MONTH(int DATE_MONTH) {
        this.DATE_MONTH = DATE_MONTH;
    }

    public String getITEM_ID() {
        return ITEM_ID;
    }

    public void setITEM_ID(String ITEM_ID) {
        this.ITEM_ID = ITEM_ID;
    }

    public String getITEM_NAME() {
        return ITEM_NAME;
    }

    public void setITEM_NAME(String ITEM_NAME) {
        this.ITEM_NAME = ITEM_NAME;
    }

    public String getBRAND_ID() {
        return BRAND_ID;
    }

    public void setBRAND_ID(String BRAND_ID) {
        this.BRAND_ID = BRAND_ID;
    }

    public String getBRAND_NAME() {
        return BRAND_NAME;
    }

    public void setBRAND_NAME(String BRAND_NAME) {
        this.BRAND_NAME = BRAND_NAME;
    }

    public String getITEM_PRICE() {
        return ITEM_PRICE;
    }

    public void setITEM_PRICE(String ITEM_PRICE) {
        this.ITEM_PRICE = ITEM_PRICE;
    }

    public String getITEM_SALES_VOLUME() {
        return ITEM_SALES_VOLUME;
    }

    public void setITEM_SALES_VOLUME(String ITEM_SALES_VOLUME) {
        this.ITEM_SALES_VOLUME = ITEM_SALES_VOLUME;
    }

    public String getITEM_SALES_AMOUNT() {
        return ITEM_SALES_AMOUNT;
    }

    public void setITEM_SALES_AMOUNT(String ITEM_SALES_AMOUNT) {
        this.ITEM_SALES_AMOUNT = ITEM_SALES_AMOUNT;
    }

    public String getCATE_NAME_LV1() {
        return CATE_NAME_LV1;
    }

    public void setCATE_NAME_LV1(String CATE_NAME_LV1) {
        this.CATE_NAME_LV1 = CATE_NAME_LV1;
    }

    public String getCATE_NAME_LV2() {
        return CATE_NAME_LV2;
    }

    public void setCATE_NAME_LV2(String CATE_NAME_LV2) {
        this.CATE_NAME_LV2 = CATE_NAME_LV2;
    }

    public String getCATE_NAME_LV3() {
        return CATE_NAME_LV3;
    }

    public void setCATE_NAME_LV3(String CATE_NAME_LV3) {
        this.CATE_NAME_LV3 = CATE_NAME_LV3;
    }

    public String getCATE_NAME_LV4() {
        return CATE_NAME_LV4;
    }

    public void setCATE_NAME_LV4(String CATE_NAME_LV4) {
        this.CATE_NAME_LV4 = CATE_NAME_LV4;
    }

    public String getCATE_NAME_LV5() {
        return CATE_NAME_LV5;
    }

    public void setCATE_NAME_LV5(String CATE_NAME_LV5) {
        this.CATE_NAME_LV5 = CATE_NAME_LV5;
    }

    public String getITEM_FAV_NUM() {
        return ITEM_FAV_NUM;
    }

    public void setITEM_FAV_NUM(String ITEM_FAV_NUM) {
        this.ITEM_FAV_NUM = ITEM_FAV_NUM;
    }

    public String getTOTAL_EVAL_NUM() {
        return TOTAL_EVAL_NUM;
    }

    public void setTOTAL_EVAL_NUM(String TOTAL_EVAL_NUM) {
        this.TOTAL_EVAL_NUM = TOTAL_EVAL_NUM;
    }

    public String getITEM_STOCK() {
        return ITEM_STOCK;
    }

    public void setITEM_STOCK(String ITEM_STOCK) {
        this.ITEM_STOCK = ITEM_STOCK;
    }

    public String getITEM_DELIVERY_PLACE() {
        return ITEM_DELIVERY_PLACE;
    }

    public void setITEM_DELIVERY_PLACE(String ITEM_DELIVERY_PLACE) {
        this.ITEM_DELIVERY_PLACE = ITEM_DELIVERY_PLACE;
    }

    public String getITEM_PROD_PLACE() {
        return ITEM_PROD_PLACE;
    }

    public void setITEM_PROD_PLACE(String ITEM_PROD_PLACE) {
        this.ITEM_PROD_PLACE = ITEM_PROD_PLACE;
    }

    public String getITEM_PARAM() {
        return ITEM_PARAM;
    }

    public void setITEM_PARAM(String ITEM_PARAM) {
        this.ITEM_PARAM = ITEM_PARAM;
    }

    public String getUSER_ID() {
        return USER_ID;
    }

    public void setUSER_ID(String USER_ID) {
        this.USER_ID = USER_ID;
    }

    public String getSHOP_NAME() {
        return SHOP_NAME;
    }

    public void setSHOP_NAME(String SHOP_NAME) {
        this.SHOP_NAME = SHOP_NAME;
    }
}
