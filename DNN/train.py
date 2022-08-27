from utils.dataset import *
from DNNNet import DNN
import tensorflow as tf
from tensorflow.compat.v1 import ConfigProto
from tensorflow.compat.v1 import InteractiveSession
from tensorflow.keras import Sequential
from tensorflow.keras import optimizers


np.set_printoptions(threshold=np.inf)

config = ConfigProto()
config.gpu_options.allow_growth = True
session = InteractiveSession(config=config)
#tf.device('CPU')

class train():
    def __init__(self,model,train_db):
        self.lr = 1e-4
        #self.optimizer = tf.optimizers.Adam(self.lr)
        self.epochs = 1000
        self.train_db=train_db
        self.model=model
        self.model.load_weights("weight/newdec_")
        self.mean = np.array([2.14622831e+02, 6.77169687e+03])
        self.std = np.array([3.84983537e+03, 3.95731272e+05])

    def __call__(self, *args, **kwargs):
        optimizer = tf.optimizers.Adam(self.lr)
        for epoch in range(20):
            print(epoch)
            for step,x in enumerate(self.train_db):

                if step==173:
                    break

           # for step in range(10):
                #x [b,8]
                with tf.GradientTape() as tape:
                    x_rec_logits= self.model(x[:,3:-2], training=False)

                    x=tf.cast(x, dtype=tf.float32)
                    #data=x[:,1:3]*self.std+self.mean
                    #pred=x_rec_logits*self.std+self.mean
                    data = x[:, 1:3]
                    pred = x_rec_logits
                    # rec_loss = tf.square(data - pred)
                    # rec_loss = tf.reduce_sum(rec_loss)
                    # print(rec_loss)
                    rec_loss = tf.losses.MSE(data,pred)
                    rec_loss = tf.reduce_sum(rec_loss)
                    #print(pred)
                    #print(rec_loss)
                    #rec_loss =tf.sqrt(tf.square(x[:,1:3]-x_rec_logits))
#346 nan

                grads = tape.gradient(rec_loss,self.model.trainable_variables)
                optimizer.apply_gradients((zip(grads,self.model.trainable_variables)))


                #if step %100==0:
                #    print(epoch, step, 'kl div:', float(kl_div), 'rec loss:', float(rec_loss))
                #if step %100==0:
                print(epoch, step, 'rec loss:', float(rec_loss),self.lr,"######################")

        self.model.save_weights('weight/DecWeight')

if __name__ == '__main__':
    # 读取数据
    # train_data = load("data/train_data2.csv")
    # #train_data_n = normalization((train_data))
    # #train_db = get_dataset(train_data_n, 32)
    # #train_data = tf.sigmoid(normalization((train_data)))
    # train_data = normalization((train_data))
    # #train_data_s = tf.sigmoid((train_data))
    # train_db = get_dataset(train_data, 64)
    dataSet = DataSet("data/data_shop.tsv", "data/data_202106789_.tsv")
    db = dataSet.get_dataset()

    # 创建模型
    model = DNN()
    model.build(input_shape=(32, 26))
#    model.summary()
    optimizer = tf.optimizers.Adam(lr=1e-3)

    # 数据训练
    t=train(model,db)
    t()



