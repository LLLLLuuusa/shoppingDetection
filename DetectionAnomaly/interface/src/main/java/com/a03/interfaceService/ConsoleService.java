package com.a03.interfaceService;

import com.a03.entity.statusEntity;

public interface ConsoleService {
    statusEntity findFiles(statusEntity status);

    statusEntity findNums(statusEntity status);

    statusEntity findErrorNums(statusEntity statusEntity);

    statusEntity findPercent(statusEntity statusEntity);
}
