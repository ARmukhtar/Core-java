package OOPpackage.EncapsulationDemo;



class tech{
    private int id;
    private String name;
    private String framework;

    public tech() {
    }

    public tech(int id, String name, String framework) {
        this.id = id;
        this.name = name;
        this.framework = framework;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }

    @Override
    public String toString() {
        return "tech{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", framework='" + framework + '\'' +
                '}';
    }
}

public class EncapsulationGenerate {

    public static void main(String[] args) {

        tech t1  = new tech(1,"java","spring");
        tech t2 = new tech(2,"phython","Django");

        System.out.println(t1.getName());

        System.out.println(t2);

    }
}
