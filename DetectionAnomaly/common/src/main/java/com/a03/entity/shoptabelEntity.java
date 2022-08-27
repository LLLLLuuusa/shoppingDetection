package com.a03.entity;

import java.io.Serializable;

public class shoptabelEntity implements Serializable {
    private String USER_ID;
    private String SHOP_NAME;
    private String DATE_MONTH;
    private String ALLCOM;
    private String PRICEERRORNUM;
    private String SCALEERRORNUM;
    private String ERROR;
    private String CAOZUO;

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

    public String getDATE_MONTH() {
        return DATE_MONTH;
    }

    public void setDATE_MONTH(String DATE_MONTH) {
        this.DATE_MONTH = DATE_MONTH;
    }

    public String getALLCOM() {
        return ALLCOM;
    }

    public void setALLCOM(String ALLCOM) {
        this.ALLCOM = ALLCOM;
    }

    public String getPRICEERRORNUM() {
        return PRICEERRORNUM;
    }

    public void setPRICEERRORNUM(String PRICEERRORNUM) {
        this.PRICEERRORNUM = PRICEERRORNUM;
    }

    public String getSCALEERRORNUM() {
        return SCALEERRORNUM;
    }

    public void setSCALEERRORNUM(String SCALEERRORNUM) {
        this.SCALEERRORNUM = SCALEERRORNUM;
    }

    public String getERROR() {
        return ERROR;
    }

    public void setERROR(String ERROR) {
        this.ERROR = ERROR;
    }

    public String getCAOZUO() {
        return CAOZUO;
    }

    public void setCAOZUO(String CAOZUO) {
        this.CAOZUO = CAOZUO;
    }

    @Override
    public String toString() {
        return "shoptabelEntity{" +
                "USER_ID='" + USER_ID + '\'' +
                ", SHOP_NAME='" + SHOP_NAME + '\'' +
                ", DATE_MONTH='" + DATE_MONTH + '\'' +
                ", ALLCOM='" + ALLCOM + '\'' +
                ", PRICEERRORNUM='" + PRICEERRORNUM + '\'' +
                ", SCALEERRORNUM='" + SCALEERRORNUM + '\'' +
                ", ERROR='" + ERROR + '\'' +
                ", CAOZUO='" + CAOZUO + '\'' +
                '}';
    }
}
