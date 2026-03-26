package OOPpackage.ObjectOrientedDemo;




class School{
    String name;
    String location;


    public School(String name, String location) {
        this.name = name;
        this.location = location;
    }
        public String schoolInfo(){
            return(" My school name is "+this.name+" and its location is "+this.location);
        }

}
class Candidate{
    String name;
    int age;
    School mySchool;

    public Candidate(String name, int age, School mySchool){
        this.name = name;
        this.age =age;
        this.mySchool = mySchool;
    }
    public void candidateInfo(){
        System.out.println("My name is "+this.name+" i am " +this.age+this.mySchool.schoolInfo());
    }
}
public class ObjectOrientedDemo5 {
    public static void main(String[] args) {

        School school1 = new School("Unilag","lagos");
//        System.out.println(school1.schoolInfo());
        School school2 = new School("Oxford","UK");
        Candidate candidate1 = new Candidate("David",21,school1);

        candidate1.candidateInfo();

    }
}
