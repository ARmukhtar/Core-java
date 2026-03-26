package FileHandling;

import java.io.File;

public class DeleteFile {

    public static void main(String[] args) {
        File file1 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file1.txt");

        if (file1.exists()){
            file1.delete();

            System.out.println("The file has been deleted");
        }
        else{
            System.out.println("The file does not exist");
        }
    }
}
