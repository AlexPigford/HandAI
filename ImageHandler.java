import java.awt.image.BufferedImage;
import java.awt.Color;
import java.awt.*;
public class ImageHandler{
    public double[] getCords(BufferedImage im){
        BufferedImage resized = new BufferedImage(NeuralNetwork.ImageSize, NeuralNetwork.ImageSize, im.getType() == 0 ? BufferedImage.TYPE_INT_ARGB : im.getType());
        Graphics2D g = resized.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.drawImage(im, 0, 0, NeuralNetwork.ImageSize, NeuralNetwork.ImageSize, null);
        g.dispose();
        im = resized;
        double maxX = 0;
        double minX = NeuralNetwork.ImageSize;
        double maxY=0;
        double minY = NeuralNetwork.ImageSize;
        boolean found = false;
        for(int i = 0;i<NeuralNetwork.ImageSize;i++){
            for(int j = 0;j<NeuralNetwork.ImageSize;j++){
                int temp = im.getRGB(i,j);
                int red= (temp >> 16) & 0xff;
                int green= (temp >> 8)& 0xff;
                int blue = (temp) & 0xff;
                if(red == 255 && blue == 0 && green == 0){
                    found = true;
                    if(i < minX){
                        minX = i;
                    }
                    if(i > maxX){
                        maxX = i;
                    }
                    if(j < minY){
                        minY = j;
                    }
                    if(j > maxY){
                        maxY = j;
                    }
                }
            }

        }
        if(!found){
            return new double[] {0,0,0,0,0}; 
        }
        return new double[] {1,(maxX+minX)/NeuralNetwork.ImageSize/2,(minY+maxY)/NeuralNetwork.ImageSize/2,(maxX-minX)/NeuralNetwork.ImageSize,(maxY-minY)/NeuralNetwork.ImageSize};
    }

    
}