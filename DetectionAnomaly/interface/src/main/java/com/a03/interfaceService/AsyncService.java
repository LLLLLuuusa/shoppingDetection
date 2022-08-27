package com.a03.interfaceService;

import java.util.List;
import java.util.concurrent.CountDownLatch;

public interface AsyncService {
    public void chunkInsertData(CountDownLatch countDownLatch, int i, List<String> chunk);

    public void chunkInsertShop(CountDownLatch countDownLatch, int i, List<String> chunk);
}
