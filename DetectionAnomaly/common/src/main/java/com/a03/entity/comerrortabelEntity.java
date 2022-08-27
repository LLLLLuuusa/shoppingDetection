package com.a03.entity;

import java.io.Serializable;

public class comerrortabelEntity implements Serializable {
    private String ITEM_ID;
    private String ITEM_NAME;
    private String DATE_MONTH;
    private String ITEM_PRICE;
    private String ITEM_SALES_VOLUME;
    private String ITEM_FAV_NUM;
    private String TOTAL_EVAL_NUM;
    private String ITEM_STOCK;
    private String ERROR_STATUS;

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

    public String getDATE_MONTH() {
        return DATE_MONTH;
    }

    public void setDATE_MONTH(String DATE_MONTH) {
        this.DATE_MONTH = DATE_MONTH;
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

    public String getERROR_STATUS() {
        return ERROR_STATUS;
    }

    public void setERROR_STATUS(String ERROR_STATUS) {
        this.ERROR_STATUS = ERROR_STATUS;
    }
}
