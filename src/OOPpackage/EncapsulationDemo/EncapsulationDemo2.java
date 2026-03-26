package OOPpackage.EncapsulationDemo;


class Animal{
    private int id;
    private String name;
    private int age ;
    private String location;


    public Animal(int id, String name, int age , String location){
        this.id = id;
        this.name = name;
        this.age = age;
        this.location =location;

    }
    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name ){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getLocation(){
        return location;
    }

    public void setId(String location){
        this.location = location;
    }

}
public class EncapsulationDemo2 {
    public static void main(String[] args) {
        Animal a1 = new Animal(1,"Pig",2,"France");
        Animal a2 = new Animal(2,"Dog",3,"UK");

        a1.setName("Hen");

        System.out.println(a1.getName());

        System.out.println(a2);
    }

}
