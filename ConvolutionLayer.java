public class ConvolutionLayer{
    Filter[] filters;
    double[][][] output;
    double[][][] rawOutput;
    double[][][][] gradients;
    double[] biasGradients;
    int filterCount;
    int stride;
    int channels, size;
    public ConvolutionLayer(int filterCount, int channels, int size, int stride){
        filters = new Filter[filterCount];
        output = new double[filterCount][][];
        rawOutput = new double[filterCount][][];
        gradients = new double[filterCount][channels][size][size];
        biasGradients = new double[filterCount];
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
        this.rawOutput = new double[filterCount][(nums[0].length-size)/stride+1][(nums[0][0].length-size)/stride+1];
        this.output = new double[filterCount][(nums[0].length-size)/stride+1][(nums[0][0].length-size)/stride+1];
        for(int g = 0;g<filters.length;g++){
            for(int i = 0;i<output[g].length;i++){
                for(int j = 0;j<output[g][i].length;j++){
                    rawOutput[g][i][j] = filters[g].calculate(j*stride,i*stride,nums);
                    this.output[g][i][j] = ReLU(rawOutput[g][i][j]);
                    output[g][i][j] = this.output[g][i][j];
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

    public void gradient(double[][][] nums, double[][][] upstreamGradient){
        for(int i = 0;i<gradients.length;i++){
            for(int j = 0;j<gradients[0].length;j++){
                for(int g = 0;g<gradients[0][0].length;g++){
                    for(int h = 0;h<gradients[0][0][0].length;h++){
                        gradients[i][j][g][h] = 0;
                    }
                }
            }
        }
        for(int i = 0;i<filterCount;i++){
            biasGradients[i] = 0;
        }
        for(int g = 0;g<filterCount;g++){
            for(int c = 0;c<channels;c++){
                for(int a = 0;a<size;a++){
                    for(int b = 0;b<size;b++){
                        for(int i = 0;i<rawOutput[0].length;i++){
                            for(int j = 0;j<rawOutput[0][0].length;j++){
                                if(rawOutput[g][i][j] > 0){
                                    gradients[g][c][a][b] += upstreamGradient[g][i][j] * nums[c][i*stride+a][j*stride+b];
                                }
                            }
                        }
                    }
                }
            }
        }
        for(int g = 0;g<filterCount;g++){
            for(int i = 0;i<upstreamGradient[0].length;i++){
                for(int j = 0;j<upstreamGradient[0][0].length;j++){
                    if(rawOutput[g][i][j] > 0){
                        biasGradients[g] += upstreamGradient[g][i][j];
                    }
                }
            }
        }
    }
    
    public void updateFilters(double rate){
        for(int i = 0;i<filters.length;i++){
            filters[i].update(gradients[i],biasGradients[i], rate);
        }
    }
    
    public double ReLU(double num){
        return Math.max(0,num);
    }
}