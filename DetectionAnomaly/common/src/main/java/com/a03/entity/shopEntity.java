package com.a03.entity;

import java.io.Serializable;

public class shopEntity implements Serializable {
    /**
     * 月份
     */
    private int DATE_MONTH;

    /**
     * 店铺id
     */
    private String USER_ID;

    /**
     * 店铺名称
     */
    private String SHOP_NAME;

    /**
     * 店铺月销量
     */
    private String SHOP_SALES_VOLUME;

    /**
     * 店铺月销售额
     */
    private String SHOP_SALES_AMOUNT;

    /**
     * 主营类型
     */
    private String MAIN_BUSINESS;

    /**
     * 经营范围
     */
    private String BUSINESS_SCOPE;

    /**
     * 店铺注册省份
     */
    private String SHOP_PROVINCE;

    /**
     * 店铺注册城市
     */
    private String SHOP_CITY;

    /**
     * 开店时间
     */
    private String SHOP_OPEN_DATE;

    /**
     * 商品描述得分
     */
    private String ITEMDESC_SCORE;

    /**
     * 服务得分
     */
    private String SERVICE_SCORE;

    /**
     * 物流得分
     */
    private String DELIVERY_SCORE;

    /**
     * 店铺经营公司所在省份
     */
    private String COMPANY_PROVINCE;

    /**
     * 店铺经营公司所在城市
     */
    private String COMPANY_CITY;

    /**
     * 店铺经营公司所在区县
     */
    private String COMPANY_COUNTY;

    /**
     * 主营发货省份
     */
    private String SHOP_DELIVERY_PROVINCE;

    /**
     * 主营发货城市
     */
    private String SHOP_DELIVERY_CITY;

    /**
     * 主营发货区县
     */
    private String SHOP_DELIVERY_COUNTY;

    public int getDATE_MONTH() {
        return DATE_MONTH;
    }

    public void setDATE_MONTH(int DATE_MONTH) {
        this.DATE_MONTH = DATE_MONTH;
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

    public String getSHOP_SALES_VOLUME() {
        return SHOP_SALES_VOLUME;
    }

    public void setSHOP_SALES_VOLUME(String SHOP_SALES_VOLUME) {
        this.SHOP_SALES_VOLUME = SHOP_SALES_VOLUME;
    }

    public String getSHOP_SALES_AMOUNT() {
        return SHOP_SALES_AMOUNT;
    }

    public void setSHOP_SALES_AMOUNT(String SHOP_SALES_AMOUNT) {
        this.SHOP_SALES_AMOUNT = SHOP_SALES_AMOUNT;
    }

    public String getMAIN_BUSINESS() {
        return MAIN_BUSINESS;
    }

    public void setMAIN_BUSINESS(String MAIN_BUSINESS) {
        this.MAIN_BUSINESS = MAIN_BUSINESS;
    }

    public String getBUSINESS_SCOPE() {
        return BUSINESS_SCOPE;
    }

    public void setBUSINESS_SCOPE(String BUSINESS_SCOPE) {
        this.BUSINESS_SCOPE = BUSINESS_SCOPE;
    }

    public String getSHOP_PROVINCE() {
        return SHOP_PROVINCE;
    }

    public void setSHOP_PROVINCE(String SHOP_PROVINCE) {
        this.SHOP_PROVINCE = SHOP_PROVINCE;
    }

    public String getSHOP_CITY() {
        return SHOP_CITY;
    }

    public void setSHOP_CITY(String SHOP_CITY) {
        this.SHOP_CITY = SHOP_CITY;
    }

    public String getSHOP_OPEN_DATE() {
        return SHOP_OPEN_DATE;
    }

    public void setSHOP_OPEN_DATE(String SHOP_OPEN_DATE) {
        this.SHOP_OPEN_DATE = SHOP_OPEN_DATE;
    }

    public String getITEMDESC_SCORE() {
        return ITEMDESC_SCORE;
    }

    public void setITEMDESC_SCORE(String ITEMDESC_SCORE) {
        this.ITEMDESC_SCORE = ITEMDESC_SCORE;
    }

    public String getSERVICE_SCORE() {
        return SERVICE_SCORE;
    }

    public void setSERVICE_SCORE(String SERVICE_SCORE) {
        this.SERVICE_SCORE = SERVICE_SCORE;
    }

    public String getDELIVERY_SCORE() {
        return DELIVERY_SCORE;
    }

    public void setDELIVERY_SCORE(String DELIVERY_SCORE) {
        this.DELIVERY_SCORE = DELIVERY_SCORE;
    }

    public String getCOMPANY_PROVINCE() {
        return COMPANY_PROVINCE;
    }

    public void setCOMPANY_PROVINCE(String COMPANY_PROVINCE) {
        this.COMPANY_PROVINCE = COMPANY_PROVINCE;
    }

    public String getCOMPANY_CITY() {
        return COMPANY_CITY;
    }

    public void setCOMPANY_CITY(String COMPANY_CITY) {
        this.COMPANY_CITY = COMPANY_CITY;
    }

    public String getCOMPANY_COUNTY() {
        return COMPANY_COUNTY;
    }

    public void setCOMPANY_COUNTY(String COMPANY_COUNTY) {
        this.COMPANY_COUNTY = COMPANY_COUNTY;
    }

    public String getSHOP_DELIVERY_PROVINCE() {
        return SHOP_DELIVERY_PROVINCE;
    }

    public void setSHOP_DELIVERY_PROVINCE(String SHOP_DELIVERY_PROVINCE) {
        this.SHOP_DELIVERY_PROVINCE = SHOP_DELIVERY_PROVINCE;
    }

    public String getSHOP_DELIVERY_CITY() {
        return SHOP_DELIVERY_CITY;
    }

    public void setSHOP_DELIVERY_CITY(String SHOP_DELIVERY_CITY) {
        this.SHOP_DELIVERY_CITY = SHOP_DELIVERY_CITY;
    }

    public String getSHOP_DELIVERY_COUNTY() {
        return SHOP_DELIVERY_COUNTY;
    }

    public void setSHOP_DELIVERY_COUNTY(String SHOP_DELIVERY_COUNTY) {
        this.SHOP_DELIVERY_COUNTY = SHOP_DELIVERY_COUNTY;
    }

    @Override
    public String toString() {
        return "shopEntity{" +
                "DATE_MONTH=" + DATE_MONTH +
                ", USER_ID='" + USER_ID + '\'' +
                ", SHOP_NAME='" + SHOP_NAME + '\'' +
                ", SHOP_SALES_VOLUME='" + SHOP_SALES_VOLUME + '\'' +
                ", SHOP_SALES_AMOUNT='" + SHOP_SALES_AMOUNT + '\'' +
                ", MAIN_BUSINESS='" + MAIN_BUSINESS + '\'' +
                ", BUSINESS_SCOPE='" + BUSINESS_SCOPE + '\'' +
                ", SHOP_PROVINCE='" + SHOP_PROVINCE + '\'' +
                ", SHOP_CITY='" + SHOP_CITY + '\'' +
                ", SHOP_OPEN_DATE='" + SHOP_OPEN_DATE + '\'' +
                ", ITEMDESC_SCORE='" + ITEMDESC_SCORE + '\'' +
                ", SERVICE_SCORE='" + SERVICE_SCORE + '\'' +
                ", DELIVERY_SCORE='" + DELIVERY_SCORE + '\'' +
                ", COMPANY_PROVINCE='" + COMPANY_PROVINCE + '\'' +
                ", COMPANY_CITY='" + COMPANY_CITY + '\'' +
                ", COMPANY_COUNTY='" + COMPANY_COUNTY + '\'' +
                ", SHOP_DELIVERY_PROVINCE='" + SHOP_DELIVERY_PROVINCE + '\'' +
                ", SHOP_DELIVERY_CITY='" + SHOP_DELIVERY_CITY + '\'' +
                ", SHOP_DELIVERY_COUNTY='" + SHOP_DELIVERY_COUNTY + '\'' +
                '}';
    }
}
