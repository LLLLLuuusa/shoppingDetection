import tensorflow as tf
import numpy as np
from tensorflow import keras
from tensorflow.keras import  layers,Sequential
from tensorflow.keras.utils import plot_model

class DNN(keras.Model):

    def __init__(self):
        super(DNN,self).__init__()

        # Encoders 7+2
        self.fc1 = tf.keras.Sequential([
            layers.Dense(20+6),
            layers.Dense(100),
            layers.Dense(200),
            layers.Dense(500),
            layers.Dense(300),
            layers.Dense(2),
        ])

        # Encoders 6+2
        # self.fc2 = tf.keras.Sequential([
        #     layers.Dense(7+12998),
        #    # layers.Dense(10),
        #    # layers.Dense(10),
        #    # layers.Dense(10),
        #     layers.Dense(1),
        # ])

        # self.dropout =layers.Dropout(0.5)



    def call(self, inputs, training=False, mask=None):
        out=self.fc1(inputs)
        # if not training:
        #     out=tf.nn.relu(out)
        #out = self.encoder(inputs)
        #out = self.decoder(out)
        #out=  self.dropout(out)

        return out

if __name__ == '__main__':
    #x = tf.random.normal([32,7+12998])
    x = tf.random.normal([32,20])
    model = DNN()
    model.build(input_shape=(32, 26))
    model.summary()
    plot_model(model,to_file='DNN模型图.png',show_shapes=True)
    print(model(x))