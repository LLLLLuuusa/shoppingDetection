import tensorflow as tf
from utils.dataset import *
import numpy as np
from matplotlib import pyplot as plt
from matplotlib import font_manager
from scipy.stats import normaltest
from tensorflow.compat.v1 import ConfigProto
from tensorflow.compat.v1 import InteractiveSession
from DNNNet import DNN
config = ConfigProto()
config.gpu_options.allow_growth = True
session = InteractiveSession(config=config)
Myfont = font_manager.FontProperties(fname="utils/font/simsun.ttc")
mean = np.array([[2.14622831e+02, 6.77169687e+03]])
std = np.array([[3.84983537e+03, 3.95731272e+05]])

def evaluation(model,db,dataSet,savePath="result/dic.txt",isWrite=False,isPrint=True):
    AllNum = 0
    with open(savePath, "w") as f:
        for step, x in enumerate(db):
            # x[id,price,scale,layer,layer-onhot20,std] [b,31]

            logits = model(x[:,3:-2]) #预测值
            print(logits*100000)
            logits = tf.clip_by_value(logits,0.0,10)
            logits = tf.cast(logits, dtype=tf.float64)


            rec_loss = x[:, 1:3]-logits #残差

            std=x[:,-2:] #标准差


            # 3倍标准差判断异常
            mask=np.logical_and((rec_loss/std)>3,(x[:, 1:3]>0.04))
            ErrorIndex,ErrorLayber=np.where(mask)

            for l,i in enumerate(ErrorIndex):
                if isPrint:
                    print(f"ID:{ int(x[i,0])}")
                itemdata=""
                if isWrite:
                    #f.write(f"{ int(x[i,0])}")
                    #打印全部信息
                    # for data in iter(dataSet.itemData[i]):
                    #     # itemdata=itemdata+data+","
                    #     itemdata = itemdata + data + "  "
                    #打印 时间  ID  类型
                    itemdata = itemdata + dataSet.itemData[i,2] + "  " + dataSet.itemData[i,0]+ "  "

                if ErrorLayber[l] == 0:
                    if isPrint:
                        print("标价异常")
                        print(f"标价: {x[i, 1] * 100000}   标价预值: {logits[i, 0] * 100000}   残差: {rec_loss[i, 0] * 100000}   标准残差: {rec_loss[i, 0] / std[i, 0]}")
                    if isWrite:
                        f.write(itemdata+"价格异常\n")

                if ErrorLayber[l] == 1:
                    if isPrint:
                        print("销量异常")
                        print(f"销量: {x[i, 2] * 100000}   销量预值: {logits[i, 1] * 100000}   残差: {rec_loss[i, 1] * 100000}    标准残差: {rec_loss[i, 1] / std[i, 1]}")
                    if isWrite:
                        f.write(itemdata+"销量异常\n")

if __name__ == '__main__':
    dataSet = DataSet("data/data_shop.tsv", "data/data_202106789.tsv")
    db = dataSet.get_dataset()

    # 创建模型
    model = DNN()
    model.build(input_shape=(32, 26))
    model.load_weights('weight/DecWeight')
    #model.summary()

    # 数据测试
    evaluation(model, db,dataSet,isWrite=True,isPrint=True)