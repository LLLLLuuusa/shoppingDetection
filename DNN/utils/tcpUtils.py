from socket import *
from AENet2 import AE
from predict import evaluation
from utils.dataset import *
from time import ctime
import tensorflow as tf
import os
from tensorflow.compat.v1 import ConfigProto
from tensorflow.compat.v1 import InteractiveSession
config = ConfigProto()
config.gpu_options.allow_growth = True
session = InteractiveSession(config=config)

def save(tcpCliSock,fileName):
    filePath=f"../data/{fileName}"
    if os.path.exists(filePath):
        os.remove(filePath)

    # print(data.decode('GBK'))
    print(fileName)
    with open(f"../data/{fileName}", "ab") as f:
        while True:
            data = tcpCliSock.recv(BUFSIZ)
            # print(data)
            # print(type(data))
            if not data:
                break
            f.write(data)
        f.close()

    tcpCliSock.close()

def runpredic(tcpCliSock,fileName):
    #读取数据
    dataSet = DataSet("../data/data_shop.tsv", f"../data/{fileName}", path_layer="DbscanLay.txt")
    db = dataSet.get_dataset()
    # 创建模型
    model = AE()
    model.build(input_shape=(32, 26))
    model.load_weights('../weight/newdec_relu')
    # 数据推理
    evaluation(model, db,dataSet,savePath="../result/dic.txt",isWrite=True,isPrint=False)
    #写入数据
    with open("../result/dic.txt", "rb") as f:
        data=f.read(BUFSIZ)
        print(len(data))
        while len(data)>0:
            tcpCliSock.send(data)
            data = f.read(BUFSIZ)
            print(len(data))
        tcpCliSock.close()

if __name__ == '__main__':
    HOST = '192.168.137.61'
    PORT = 9999
    BUFSIZ = 1024
    ADDR = (HOST, PORT)

    tcpSerSock = socket(AF_INET, SOCK_STREAM)  # 创建套接字
    tcpSerSock.bind(ADDR)  # 绑定IP和端口
    tcpSerSock.listen(5)  # 监听端口，最多5人排队

    while True:
        print('等待客户端连接...')
        tcpCliSock, addr = tcpSerSock.accept()  # 建立连接
        print('...connected from:', addr)

        runType = tcpCliSock.recv(BUFSIZ)
        print(runType)
        runType = runType.decode()
        runType = runType.split(",")

        if(runType[0]=='save'):
            save(tcpCliSock,runType[1])
            print("文件保存完毕")
        if(runType[0]=='predict'):
            runpredic(tcpCliSock,runType[1])
