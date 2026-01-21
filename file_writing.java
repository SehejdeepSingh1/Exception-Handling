import java.io.FileWriter;
import java.io.IOException;

public class file_writing {
    public static void main(String[] args) {
        try{
            FileWriter f2=new FileWriter("myFile.txt");
            f2.write("Java files are good !!");
            f2.close();
        }catch(IOException e){
            System.out.println("Error occured");
        }

    }
}
