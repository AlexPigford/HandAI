import java.io.*;
import java.awt.image.*;
import javax.imageio.ImageIO;
public class Photo{
    double[] ans;
    double[][][] input2;
    double[] input;
    public Photo(double[] input, double[] ans, int h, int l){
        this.input = input;
        this.input2 = new double[3][h][l];
        for(int g = 0;g<3;g++){
            for(int i = 0;i<h;i++){
                for(int j = 0;j<l;j++){
                    input2[g][i][j] = input[g*h*l+i*l+j];
                }
            }
        }
        this.ans = ans;
    }
    public Photo(File file, double[] ans,int h, int l) throws Exception{
        this.ans = ans;
        
        input = NeuralNetwork.linearlize(NeuralNetwork.convertToUseable(ImageIO.read((file))));
        this.input2 = new double[3][h][l];
        for(int g = 0;g<3;g++){
            for(int i = 0;i<h;i++){
                for(int j = 0;j<l;j++){
                    input2[g][i][j] = input[g*h*l+i*l+j];
                }
            }
        }
    }
    
}