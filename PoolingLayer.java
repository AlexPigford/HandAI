public class PoolingLayer{
    int poolSize;
    public PoolingLayer(int poolSize){
        this.poolSize = poolSize;
    }
    public double[][][] calculate(double[][][] nums){
        double[][][] output = new double[nums.length][nums[0].length/poolSize][nums[0][0].length/poolSize];
        for(int g = 0;g<nums.length;g++){
            for(int i = 0;i<output[g].length;i++){
                for(int j = 0;j<output[g][i].length;j++){
                    double max = Double.NEGATIVE_INFINITY;
                    for(int i1 = 0;i1 < poolSize;i1++){
                        for(int j1 = 0;j1<poolSize;j1++){
                            max = Math.max(max,nums[g][i*poolSize+i1][j*poolSize+j1]);
                        }
                    }
                    output[g][i][j] = max;
                }
            }
        }
        return output;
    }
}