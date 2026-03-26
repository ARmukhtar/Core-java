package FileHandling;

import java.io.*;

public class FileHandNewMethod {

    public static void main(String[] args) throws Exception {
        File file1 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file1.txt");
        FileOutputStream fos = new FileOutputStream(file1);
        DataOutputStream dos = new DataOutputStream(fos);

        dos.writeUTF("Hello java file in the stream \n hello my java code");

//        System.out.println("The file has been created successfully");

        // To read the content in the file
        FileInputStream fis = new FileInputStream(file1);
        DataInputStream dis = new DataInputStream(fis);

        String str = dis.readUTF();

        System.out.println(str);

    }

}
