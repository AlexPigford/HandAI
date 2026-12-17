public class PoolingLayer{
    int poolSize;
    int[][][][] most;
    public PoolingLayer(int poolSize){
        this.poolSize = poolSize;
    }
    public double[][][] calculate(double[][][] nums){
        most = new int[nums.length][nums[0].length/poolSize][nums[0][0].length/poolSize][2];
        double[][][] output = new double[nums.length][nums[0].length/poolSize][nums[0][0].length/poolSize];
        for(int g = 0;g<nums.length;g++){
            for(int i = 0;i<output[g].length;i++){
                for(int j = 0;j<output[g][i].length;j++){
                    double max = Double.NEGATIVE_INFINITY;
                    for(int i1 = 0;i1 < poolSize;i1++){
                        for(int j1 = 0;j1<poolSize;j1++){
                            if(max<nums[g][i*poolSize+i1][j*poolSize+j1]){
                                max = nums[g][i*poolSize+i1][j*poolSize+j1];
                                most[g][i][j][0] = i*poolSize+i1;
                                most[g][i][j][1] = j*poolSize+j1;
                            }
                        }
                    }
                    output[g][i][j] = max;
                }
            }
        }
        return output;
    }
    public double[][][] gradient(double[][][] input, int fc, int pH,int pW){
        double[][][] gradient = new double[fc][pH*poolSize][poolSize*pW];
        for(int g = 0;g<fc;g++){
            for(int i = 0;i<pH;i++){
                for(int j = 0;j<pW;j++){
                    gradient[g][most[g][i][j][0]][most[g][i][j][1]] += input[g][i][j];
                }
            }
        }
        return gradient;
    }
}