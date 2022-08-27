package com.a03.interfaceService;

import com.a03.entity.CountDownLatchEntity;
import org.apache.commons.io.LineIterator;

import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public interface UploadService {

    void chunkInsertData(CountDownLatch countDownLatch, int i, List<String> chunk);

    void chunkInsertShop(CountDownLatch countDownLatch, int i, List<String> chunk);

}
