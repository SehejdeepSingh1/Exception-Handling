import java.io.FileNotFoundException;
import java.util.*;
import java.io.File;

public class file_reading {
    public static void main(String[] args) {
        try{
            File obj=new File("myfile.txt");
            Scanner reader=new Scanner(obj);

            while(reader.hasNextLine()){
                String data=reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        }catch(FileNotFoundException e){
            System.out.println(("Error has occured"));
        }
    }   
}
