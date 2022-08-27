import pandas as pd
import numpy as np
import json
import tensorflow as tf
#nep.set_printoptions(threshold=np.inf)
#pd.st_option('display.max_columns', None)
#pd.set_option('display.max_columns', None)

class DataSet():
    def __init__(self,path_shop, path_data,path_layer="utils/DbscanLay.txt"):
        self.path_shop=path_shop
        self.path_data=path_data
        self.shop,self.data=self.load(path_shop, path_data)
        self.layer=self.loadLayer(path_layer)
        self.std=np.array([[0.00127963,0.00192135],
          [0.01338004,0.03546048],
          [0.05231236,0.04760146],
          [0.00885271,0.03445773],
          [0.00507321,0.01936146],
          [0.00460072,0.03131318],
          [0.00590741,0.29599412],
          [0.0037472 ,0.03245275],
          [0.00177522,0.00453423],
          [0.01338576,0.06078583],
          [0.00814324,0.20656628],
          [0.03155613,0.00978772],
          [0.02922445,0.02527083],
          [0.23338199,0.02442292],
          [0.00885019,0.00890087],
          [0.00899796,0.12152328],
          [0.07793397,0.06214401],
          [6.86430806e-04,3.36782503e+00],
          [0.0058168, 0.04227911],
          [0.02941572,0.02218761]])
        self.max = np.array([1000000,1000000,1000000,1000000,
                             10000000,5,5,5])
        self.itemData = None

    def repeat(self,path_shop, path_data):
        self.shop,self.data=self.load(path_shop, path_data)

    def getItemData(self):
        return self.itemData

    #读取数据
    def load(self,path_shop, path_data):
        shop = pd.read_table(path_shop, header=0, encoding='ANSI')
        # data = pd.read_table(path_data,header=0,encoding='ANSI', quoting=3,chunksize=100000,low_memory=False,error_bad_lines=False)
        data = pd.read_table(path_data, header=0, encoding='ANSI', quoting=3, chunksize=100000, low_memory=False)
        return shop, data

    #读取类型及其编号,转化为字典
    def loadLayer(self,path):
        file = open(path, 'r')
        js = file.read()
        dic = json.loads(js)
        file.close()

        return dic

    #数据预处理
    def normalization(self,data):
        #获取数据,并归一化
        values = data[:, 1:9]#[b,8]
        values = np.clip(values,0,1000000)
        values =tf.cast((values/self.max)*10, dtype=tf.float64)

        #获取layeronehot
        layer = tf.cast(data[:, 9], dtype=tf.int32)#[b,1]
        layers = tf.cast(tf.one_hot(layer, depth=21)[:, 1:],dtype=tf.float64)#[b,20]

        # 获取数据标准差
        valuesStd = self.std[layer]

        #id+数据+onhot+标准差
        data = tf.concat([tf.expand_dims(data[:,0],axis=1), values], axis=1)#[b,1+8]
        data = tf.concat([data, layers], axis=1)#[b,9+20]
        data = tf.concat([data, valuesStd], axis=1)  #[b,29+1]
        return data

    # 创建db文件
    def get_dataset(self):
        db = tf.data.Dataset.from_generator(self.gen,output_types=tf.float64)
        return db

    # 使用迭代器分块读取数据(文件过大)
    def gen(self):
        for chunk in self.data:
            chunk = self.shop.merge(chunk, on=['DATA_MONTH', 'USER_ID','SHOP_NAME'], how='right')
            Types = chunk[
                ['CATE_NAME_LV1', 'CATE_NAME_LV2', 'CATE_NAME_LV3', 'CATE_NAME_LV4', 'CATE_NAME_LV5']].fillna(
                "").values.astype(np.str)
            concatStr = np.char.add(Types[:, 0], Types[:, 1])
            concatStr = np.char.add(concatStr, Types[:, 2])
            concatStr = np.char.add(concatStr, Types[:, 3])
            concatStr = np.char.add(concatStr, Types[:, 4])
            layer=np.vectorize(self.layer.get)(concatStr)
            self.itemData = chunk[[
                'ITEM_ID', 'ITEM_NAME', 'DATA_MONTH', 'ITEM_PRICE', 'ITEM_SALES_VOLUME', 'ITEM_FAV_NUM', 'TOTAL_EVAL_NUM', 'ITEM_STOCK']].fillna(
                "").values.astype(np.str)
            chunk = chunk[
                ['ITEM_ID','ITEM_PRICE', 'ITEM_SALES_VOLUME', 'ITEM_FAV_NUM', 'TOTAL_EVAL_NUM', 'ITEM_STOCK', 'ITEMDESC_SCORE',
                 'SERVICE_SCORE', 'DELIVERY_SCORE']].fillna(0.0).astype(np.float)

            chunk = np.concatenate((chunk, np.expand_dims(layer, 1)), axis=1)
            chunk=self.normalization(chunk)
            #
            yield chunk
        self.repeat(self.path_shop,self.path_data)


if __name__ == '__main__':
    dataSet=DataSet("../data/data_shop.tsv", "../data/data_202106.tsv")
    db=dataSet.get_dataset()
    for step,x in enumerate(db):
        #print(step*300)
        print("ITEM_ID:",(x[:,0]))
        print("########################################")

    #print(c)