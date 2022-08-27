package com.a03.entity;

import java.io.Serializable;
import java.util.concurrent.CountDownLatch;

public class CountDownLatchEntity extends CountDownLatch implements Serializable {

    private  CountDownLatch countDownLatch;

    public CountDownLatchEntity(int count) {
        super(count);
    }

    public CountDownLatch getCountDownLatch() {
        return countDownLatch;
    }

    public void setCountDownLatch(CountDownLatch countDownLatch) {
        this.countDownLatch = countDownLatch;
    }
}
