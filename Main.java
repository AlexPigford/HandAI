import java.util.*;
import java.io.*;
import java.awt.*;

public class Main{
    public static void main(String[] args) throws Exception{
        NeuralNetwork nn = new NeuralNetwork(3);
        nn.setAll(3072,new int[]{128,64},25);
        HandDataSet train = new HandDataSet();
        train.load(new File("C:\\Users\\alexp\\HandAI\\data\\train"));
        HandDataSet test = new HandDataSet();
        test.load(new File("C:\\Users\\alexp\\HandAI\\data\\test"));
        double loss = nn.loss(test.photos);
        for(int i = 0;i<7;i++){
            System.out.println(loss);
            nn.train(train.photos,.01);
            loss = nn.loss(test.photos);
            System.out.println(loss);
        }
    }
}