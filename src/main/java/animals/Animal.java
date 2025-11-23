package animals;

public abstract class Animal implements AnimalMove {
    private String name;
    private int age;
    private double weight;

    public Animal() {
        this.name = "unknown";
        this.age = 0;
        this.weight = 0.0;
    }

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    public Animal(String name) {
        this(name, 0, 0.0);
    }

    public abstract void eat();
    public abstract void getVoice();

    public String getName()   { return name; }
    public int    getAge()    { return age; }
    public double getWeight() { return weight; }

    public void setName(String name)     { this.name = name; }
    public void setAge(int age)          { this.age = age; }
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public String toString() {
        return "Animal{name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                '}';
    }
}
