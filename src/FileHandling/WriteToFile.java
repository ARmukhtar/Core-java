package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {

    public static void main(String[] args) throws IOException {
        File file1 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file1.txt");

        FileWriter fr = new FileWriter(file1);

        fr.write("King of Java \n Hello guys ");

        fr.append('t'); // adding t at the end of the contents

        fr.write(" Another Text");

        fr.close();


        System.out.println("Done bro");


    }
}
