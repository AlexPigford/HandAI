public class Filter{
    int channels, size;
    double[][][] weights;
    double bias;
    public Filter(int channels, int size){
        this.channels = channels;
        this.size = size;
        weights = new double[channels][size][size];
        for(int i = 0;i<channels;i++){
            for(int j = 0;j<size;j++){
                for(int g = 0;g<size;g++){
                    weights[i][j][g] = Math.random()-.5;
                }
            }
        }
        bias=Math.random()-.5;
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
        return ReLU(sum);
    }
    
    public double ReLU(double num){
        return Math.max(0,num);
    }
}