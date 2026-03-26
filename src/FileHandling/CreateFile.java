package FileHandling;

import java.io.File;
import java.io.IOException;

public class CreateFile {

    public static void main(String[] args) throws IOException {
//        File file1 = new File("file2.text");

        File file1 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file1.txt");
        System.out.println("Hello");



        if(file1.createNewFile()){
            System.out.println(file1.getName());
        }
        else {
            System.out.println("File already exist");
        }
    }
}
