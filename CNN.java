public class CNN{
    ConvolutionLayer cl;
    PoolingLayer pl;
    NeuralNetwork nn;
    public CNN(int inputHeight,int inputWidth,int f, int c,int fsize,int s,int psize, int nsize,int hiddensize,int nout){
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        nn = new NeuralNetwork(nsize);
        nn.setAll((((inputHeight-fsize)/s+1)/psize)*(((inputWidth-fsize)/s+1)/psize)*f,hiddensize,nout);
    }

    public CNN(int inputSize,int f, int c,int fsize,int s,int psize, int nsize,int hiddensize,int nout){
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        nn = new NeuralNetwork(nsize);
        nn.setAll((((inputSize-fsize)/s+1)/psize)*(((inputSize-fsize)/s+1)/psize)*f,hiddensize,nout);
    }

    public CNN(int f, int c,int fsize,int s,int psize, NeuralNetwork nn){
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        this.nn = nn;

    }
    
    public double[] calculate(double[][][] nums){
        return nn.calculate(cl.flatten(pl.calculate(cl.calculate(nums))));
    }
}