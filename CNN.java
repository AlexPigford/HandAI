import java.util.ArrayList;
import java.util.Random;

public class CNN{
    ConvolutionLayer cl;
    PoolingLayer pl;
    NeuralNetwork nn;
    double[] lastInput;
    int inputHeight, inputWidth,f,c,fsize,s,psize,nsize,hiddensize,nout;
    public CNN(int inputHeight,int inputWidth,int f, int c,int fsize,int s,int psize, int nsize,int hiddensize,int nout){
        this.inputHeight = inputHeight;
        this.inputWidth = inputWidth;
        this.f = f;
        this.s =s;
        this.fsize = fsize;
        this.psize = psize;
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        nn = new NeuralNetwork(nsize);
        nn.setAll((((inputHeight-fsize)/s+1)/psize)*(((inputWidth-fsize)/s+1)/psize)*f,hiddensize,nout);
    }

    public CNN(int inputSize,int f, int c,int fsize,int s,int psize, int nsize,int hiddensize,int nout){
        this.inputHeight = inputSize;
        this.inputWidth = inputSize;
        this.f = f;
        this.fsize = fsize;
        this.s =s;
        this.psize = psize;
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        nn = new NeuralNetwork(nsize);
        nn.setAll((((inputSize-fsize)/s+1)/psize)*(((inputSize-fsize)/s+1)/psize)*f,hiddensize,nout);
    }

    public CNN(int inputSize, int f, int c,int fsize,int s,int psize, NeuralNetwork nn){
        this.inputHeight = inputSize;
        this.inputWidth = inputSize;
        this.f = f;
        this.fsize = fsize;
        this.s =s;
        this.psize = psize;
        cl = new ConvolutionLayer(f,c,fsize,s);
        pl = new PoolingLayer(psize);
        this.nn = nn;

    }

    public double[][][] reshapeInputGradients(double[] input){
        double[][][] reshaped = new double[f][((inputHeight-fsize)/s+1)/psize][((inputWidth-fsize)/s+1)/psize];
        for(int g = 0;g<f;g++){
            for(int i = 0;i<reshaped[g].length;i++){
                for(int j = 0;j<reshaped[g][i].length;j++){
                    reshaped[g][i][j] = input[g*reshaped[0][0].length*reshaped[0].length+i*reshaped[0][0].length+j];
                }
            }
        }
        return reshaped;
    }

    public void backpropagate(double[][][] nums, double[] ans){
        double[][][] first = cl.calculate(nums);
        double[][][] second = pl.calculate(first);
        lastInput = cl.flatten(second);
        double[] third = nn.calculateInputGradients(lastInput,ans);
        double[][][] forth = pl.gradient(reshapeInputGradients(third),f,((inputHeight-fsize) / s+1)/psize,((inputWidth-fsize)/ s+1) /psize);
        cl.gradient(nums,forth);
    }

    public double[][][] calculatePoolingGradients(double[] input, double[] ans){
        return pl.gradient(reshapeInputGradients(nn.calculateInputGradients(input,ans)),f,((inputHeight-fsize)/s+1)/psize,((inputWidth-fsize)/s+1)/psize);
    }

    public double[] calculate(double[][][] nums){
        return nn.calculate(cl.flatten(pl.calculate(cl.calculate(nums))));
    }

    public void train(double[][][] nums, double[] ans, double rate){
        backpropagate(nums,ans);
        nn.updateWeights(lastInput,rate);
        cl.updateFilters(rate);
    }

    public void train(Photo p, double rate){
        train(p.input2,p.ans,rate);
    }

    public void train(ArrayList<Photo> p, double rate){
        int[] order = new int[p.size()];
        for(int i = 0;i<order.length;i++){
            order[i] = i;
        }
        shuffleArray(order);
        for(int i = 0;i<p.size();i++){
            train(p.get(order[i]),rate);
        }
    }

    public double loss(double[][][] inputs, double[] ans){
        double[] think = calculate(inputs);
        double sum = 0;
        int count = 0;
        for(int i = 0;i<ans.length;i+=5){
            if(ans[i] >= .5){
                for(int j = 0;j<5;j++){
                    count++;
                    sum+=Math.pow(ans[i+j] - think[i+j],2);
                }
            }
            else if(think[i] >= .5){
                count++;
                sum+=think[i]*think[i];
            }
        }
        return sum/count;
    }

    public double loss(double[][][][] inputs, double[][] ans){
        double sum = 0;
        for(int i = 0;i<inputs.length;i++){
            sum+=loss(inputs[i],ans[i]);
        }
        return sum/inputs.length;
    }
    
    public double loss(Photo p){
        return loss(p.input2,p.ans);
    }
    
    public double loss(ArrayList<Photo> ps){
        double sum = 0;
        for(Photo p : ps){
            sum+=loss(p);
        }
        return sum/ps.size();
    }
    
    public static void shuffleArray(int[] array) {
        Random rand = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int randomIndex = rand.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[randomIndex];
            array[randomIndex] = temp;
        }
    }
}