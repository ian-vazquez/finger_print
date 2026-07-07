import java.util.Scanner;
import java.io.IOException;
import java.io.File;

public class FingerPrint{
    private String name;
    private int year;
    private int cols;
    private int rows;
    private String[][] data;

    public FingerPrint (String url) throws IOException{
        File file = new File(url);
        Scanner input = new Scanner(file);

        this.name = input.nextLine();
        this.year = input.nextInt();
        this.rows = input.nextInt();
        this.cols = input.nextInt();
        

        this.data = new String[this.rows][this.cols];
        input.nextLine();

        for (int i = 0; i < this.rows; i++){
            String line = input.nextLine();
            for (int j = 0; j < this.cols; j++){
                this.data[i][j] = line.charAt(j) + "";
            }
        }
        input.close();
    }

public FingerPrint(String name, int year, int cols, int rows, String[][] data){
    this.name = name;
    this.year = year;
    this.cols = cols;
    this.rows = rows;
    this.data = data;
}

public void setName(String name){
    this.name = name;
}
public void setYear(int year){
    this.year = year;
}
public void setCols(int cols){
    this.cols = cols;
}
public void setRows(int rows){
    this.rows = rows;
}
public void setData(String[][] data){
    this.data = data;
}

public String getName(){
    return this.name;
}
public int getYear(){
    return this.year;
}
public int getCols(){
    return this.cols;
}
public int getRows(){
    return this.rows;
}
public String[][] getData(){
    return this.data;
}
public int getNumberOfPixels(){
    return this.rows * this.cols;
}

public void getImage(){
    for (int i = 0; i < this.rows; i++){
        for (int j = 0; j < this.cols; j++){
            System.out.print(this.data[i][j]);
        }
        System.out.println();
    }
}
public String toString(){
    return "Fingerprint for: "+ this.name + ". Year registered: " + this.year + ". Number of pixels: " + getNumberOfPixels() + ".";
}


public Boolean equals (FingerPrint user2) throws IOException{
    boolean match = true;

        FingerPrint original = new FingerPrint("Original.txt");
        if(original.getNumberOfPixels() != user2.getNumberOfPixels()){
            match = false;
        } else {
            for (int i = 0; i < original.getRows(); i++){
                for (int j = 0; j < original.getCols(); j++){
                    if (!original.getData()[i][j].equals(user2.getData()[i][j])){
                        match = false;
                    }
                }
            }
        }
        return match;
    }
}

  

