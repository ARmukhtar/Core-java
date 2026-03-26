package FileHandling;

import java.io.*;

class Candidate implements Externalizable {

    private static final Long serialVersionUID = 2L;
    private String name;
    private int age;
    private String gender;


    public Candidate() {

    }

    public Candidate(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }




    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(name);
        out.writeInt(age);

    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = (String) in.readObject();
        age = in.readInt();

    }
}
public class Externalisation {
    public static void main(String[] args) throws Exception{
        Candidate c1 = new Candidate();

        c1.setName("David");
        c1.setAge(21);
        c1.setGender("Male");
//        System.out.println(c1.getGender());

        File file2 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file12.txt");
//        FileOutputStream fos = new FileOutputStream(file2);
//        ObjectOutputStream os = new ObjectOutputStream(fos);
//        os.writeObject(c1); // For serialization
//        System.out.println("The student object has been serialized successfully");


        FileInputStream fis = new FileInputStream(file2);
        ObjectInputStream is = new ObjectInputStream(fis);
        Candidate c2 = (Candidate) is.readObject();
        System.out.println(c2.getAge());
        System.out.println(c2.getName());
        System.out.println(c2.getGender());
    }
}
