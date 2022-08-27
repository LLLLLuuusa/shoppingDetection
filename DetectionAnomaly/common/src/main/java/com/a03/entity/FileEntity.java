package com.a03.entity;

import java.io.Serializable;

public class FileEntity implements Serializable {
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 修改时间
     */
    private String modifyTime;
    /**
     * 文件类别
     */
    private String fileType;
    /**
     * 文件大小
     */
    private String fileSize;

    /**
     * 预览地址
     */
    private String address;

    public FileEntity(String fileName, String modifyTime, String fileType, String fileSize, String address) {
        this.fileName = fileName;
        this.modifyTime = modifyTime;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.address = address;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(String modifyTime) {
        this.modifyTime = modifyTime;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileSize() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
