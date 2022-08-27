package com.a03.utils;


import org.springframework.stereotype.Component;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

@Component
public class client {
    private static String ip="192.168.137.61";
    public static void sendFile(String filepath){
        File file = new File(filepath);

        //1、服务器的地址
        InetAddress addr = null;
        int port = 9999;
        //2、创建一个socket连接
        Socket socket = null;
        //3、发送消息
        OutputStream os = null;
        //4 读取文件
        InputStream in = null;

        try {
            in = new FileInputStream(file);
            addr = InetAddress.getByName(ip);
            socket = new Socket(addr, port);
            os = socket.getOutputStream();


            os.write(("save,"+file.getName()).getBytes());

            System.gc();


           // 向服务器发送[文件字节内容]
            byte[] data = new byte[1024];
            int i = 0;
            while((i = in.read(data)) != -1) {
                os.write(data, 0, i);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                in.close();
                os.close();
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }


    }

    public static void runPyPredict(String fileName){
        System.out.println(fileName);
        //1、服务器的地址
        InetAddress addr = null;
        int port = 9999;
        //2、创建一个socket连接
        Socket socket = null;
        //3、发送命令消息
        OutputStream sos = null;
        //4、接收消息
        InputStream sis = null;
        //5、保存结果
        OutputStream os = null;
//        BufferedOutputStream bos = null;

        //Scanner in = new Scanner(System.in);


        try {
            addr = InetAddress.getByName(ip);
            socket = new Socket(addr, port);
            sos = socket.getOutputStream();
            sis = socket.getInputStream();
            os = new FileOutputStream("mk/result/dic.txt");
//            bos = new BufferedOutputStream(new FileOutputStream("mk/result/dic.txt"));
            //向py发送predict命令,并指定检测文件
            sos.write(("predict,"+fileName).getBytes());


            //接收py发送回的结果
            byte[] bs = new byte[1024];
            int len;
            while ((len = sis.read(bs)) != -1){
                os.write(bs,0,len);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                os.close();
                sis.close();
                sos.close();
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }

    public static void main(String[] args) {
        sendFile("mk/data/demodata.tsv");
        //runPyPredict("mk/data/demodata.tsv");
    }

}