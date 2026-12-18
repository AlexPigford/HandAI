import java.util.Random;

public class Filter{
    int channels, size;
    double[][][] weights;
    static Random rand = new Random();
    double bias;
    public Filter(int channels, int size){
        this.channels = channels;
        this.size = size;
        weights = new double[channels][size][size];
        double std = std();
        for(int i = 0;i<channels;i++){
            for(int j = 0;j<size;j++){
                for(int g = 0;g<size;g++){
                    weights[i][j][g] = rand.nextGaussian()*std;
                }
            }
        }
        bias=0;
    }
    
    public double std(){
        return Math.sqrt(2.0/(channels*size*size));
    }
    
    public double calculate(int x, int y, double[][][] nums){
        double sum = 0;
        for(int g = 0;g<channels;g++){
            for(int i = 0;i<size;i++){
                for(int j = 0;j<size;j++){
                    sum+=weights[g][i][j]*nums[g][y+i][x+j];
                }
            }
        }
        sum+=bias;
        return sum;
    }
    
    public void update(double[][][] gradients, double biasGradient, double rate){
        bias -= biasGradient*rate;
        for(int g = 0;g<gradients.length;g++){
            for(int i = 0;i<gradients[0].length;i++){
                for(int j = 0;j<gradients[0][0].length;j++){
                    weights[g][i][j] -= rate*gradients[g][i][j];
                }
            }
        }
    }
    
    public double ReLU(double num){
        return Math.max(0,num);
    }
}