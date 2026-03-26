package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileInfo {
    public static void main(String[] args) throws IOException {
        File file1 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file1.txt");

        if(file1.exists()){
            System.out.println(file1.getName());
            System.out.println(file1.getAbsoluteFile());
            System.out.println(file1.canRead());
            System.out.println(file1.canWrite());
            System.out.println(file1.length());
        }

        else{
            file1.createNewFile();
            System.out.println(file1.getName());
            System.out.println(file1.getAbsoluteFile());
            System.out.println(file1.canRead());
            System.out.println(file1.canWrite());
            System.out.println(file1.length());
//            System.out.println("The file does not exist");
        }
    }
}
