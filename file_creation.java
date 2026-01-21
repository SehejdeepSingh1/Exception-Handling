import java.io.File;
import java.io.IOException;

public class file_creation {
    public static void main(String[] args) {
        
        try{
            File f1=new File("myFile.txt");
            if(f1.createNewFile()){
                System.out.println("File is created "+f1.getName());
            }else{
                System.out.println("File already exists");
            }
        }
        catch(IOException e){
            System.out.println("An error has occured");
            // e.printStackTrace();
        }
    }
}
