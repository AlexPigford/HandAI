import java.io.*;
import java.util.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
public class HandDataSet{
    ArrayList<Photo> photos = new ArrayList<Photo>();
    public static int MaxCount = 2000;
    public HandDataSet(){

    }

    public void load(File folder) throws Exception{
        for(File f : folder.listFiles()){
            if(photos.size()>=MaxCount){
                break;
            }
            String name = f.getAbsolutePath();
            if(name.substring(name.length()-3).equals("xml")){
                photos.add(new Photo(new File(name.substring(0,name.length()-3)+"jpg"),getOne(new File(name)),64,64));
            }
        }
    }

    public double[] getOne(File f)throws Exception{
        TreeMap<Double,double[]> sorting = new TreeMap<Double,double[]>();
        double[] ans = new double[25];
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(f);
        NodeList objects = doc.getElementsByTagName("object");
        for(int i = 0; i < objects.getLength(); i++){
            Element object = (Element) objects.item(i);

            Element box = (Element)object.getElementsByTagName("bndbox").item(0);
            int xmin = Integer.parseInt(box.getElementsByTagName("xmin").item(0).getTextContent());
            int xmax = Integer.parseInt(box.getElementsByTagName("xmax").item(0).getTextContent());
            int ymin = Integer.parseInt(box.getElementsByTagName("ymin").item(0).getTextContent());
            int ymax = Integer.parseInt(box.getElementsByTagName("ymax").item(0).getTextContent());
            double[] temp = new double[5];
            temp[0] = 1;
            temp[1] =(xmax+xmin)/832.0;
            temp[2]= (ymax+ymin)/832.0;
            temp[3] = (xmax-xmin)/ 416.0;
            temp[4] = (ymax-ymin)/416.0;
            sorting.put(temp[1],temp);
        }
        int left =0;
        for(double d : sorting.keySet()){
            if(left == 5){
                break;
            }

            double[] temp = sorting.get(d);
            for(int i = 0;i<5;i++){
                ans[i+left*5] = temp[i];
            }
            left++;
        }
        return ans;
    }
    public Photo getRandomPhoto(){
        return photos.get((int)(Math.random()*photos.size()));
    }
}