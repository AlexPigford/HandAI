import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.image.*;
import javax.imageio.*;
public class Main{
    public static void main(String[] args) throws Exception{
        NeuralNetwork nn = new NeuralNetwork(4);
        nn.setAll(NeuralNetwork.ImageSize*NeuralNetwork.ImageSize*3,new int[]{256,128,64},25);
        HandDataSet train = new HandDataSet();
        train.load(new File("C:\\Users\\alexp\\HandAI\\data\\train"));
        HandDataSet test = new HandDataSet();
        test.load(new File("C:\\Users\\alexp\\HandAI\\data\\test"));
        System.out.println(train.photos.size());
        double loss = nn.loss(test.photos);
        System.out.println(loss);

        for(int i = 0;i<7;i++){

            nn.trainHand(train.photos,.01);
            loss = nn.loss(test.photos);
            System.out.println(loss);
        }
        System.out.println("\n");
        for(int j = 1;j<=10;j++){
            Photo rand = test.getRandomPhoto();
            Color[][] im = (NeuralNetwork.convertToImage(NeuralNetwork.delinearlize(rand.input,NeuralNetwork.ImageSize*3,NeuralNetwork.ImageSize)));
            BufferedImage image = NeuralNetwork.convertToBufferedImage(im);
            double[] ans = nn.calculate(rand.input);

            for(int i = 0;i<5;i++){
                double x1 = -1;
                double y1 = -1;
                if(ans[i*5] > .5){
                    x1 = ans[i*5+1]*NeuralNetwork.ImageSize;
                    y1 = ans[i*5+2]*NeuralNetwork.ImageSize;
                    int x = (int)Math.round(ans[i*5+1]*(NeuralNetwork.ImageSize-1));
                    int y = (int)Math.round(ans[i*5+2]*(NeuralNetwork.ImageSize-1));
                    image.setRGB(x,y,new Color(0,255,0).getRGB());
                }
                if(rand.ans[i*5] > .5){
                    int x = (int)Math.round(rand.ans[i*5+1]*(NeuralNetwork.ImageSize-1));
                    int y = (int)Math.round(rand.ans[i*5+2]*(NeuralNetwork.ImageSize-1));
                    image.setRGB(x,y,new Color(255,0,0).getRGB());
                    if(x1 == -1 || y1 == -1){
                        System.out.println("wrong");
                    }
                    else{
                        System.out.println(Math.sqrt((x1-rand.ans[i*5+1]*NeuralNetwork.ImageSize)*(x1-rand.ans[i*5+1]*NeuralNetwork.ImageSize)+(y1-rand.ans[i*5+2]*NeuralNetwork.ImageSize)*(y1-rand.ans[i*5+2]*NeuralNetwork.ImageSize)));
                    }
                }
            }
            File f = new File("C:\\Users\\alexp\\HandAI\\Answers\\hand" + j + ".png");
            ImageIO.write(image,"png",f);
        }
    }
}