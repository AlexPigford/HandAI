public class ConvolutionLayer{
    Filter[] filters;
    int filterCount;
    int stride;
    int channels, size;
    public ConvolutionLayer(int filterCount, int channels, int size, int stride){
        filters = new Filter[filterCount];
        this.channels = channels;
        this.size = size;
        for(int i = 0;i<filterCount;i++){
            filters[i] = new Filter(channels, size);
        }
        this.filterCount = filterCount;
        this.stride = stride;
    }
    public double[][][] calculate(double[][][] nums){
        double[][][] output = new double[filterCount][(nums[0].length-size)/stride+1][(nums[0][0].length-size)/stride+1];
        for(int g = 0;g<filters.length;g++){
            for(int i = 0;i<output[g].length;i++){
                for(int j = 0;j<output[g][i].length;j++){
                    output[g][i][j] = filters[g].calculate(j*stride,i*stride,nums);
                }
            }
        }
        return output;
    }
    public double[] flatten(double[][][] nums){
        double[] output = new double[nums.length*nums[0].length*nums[0][0].length];
        for(int g = 0;g<nums.length;g++){
            for(int i = 0;i<nums[0].length;i++){
                for(int j = 0;j<nums[0][0].length;j++){
                    output[g*nums[0].length*nums[0][0].length+i*nums[0][0].length+j] = nums[g][i][j];
                }
            }
        }
        return output;
    }
}