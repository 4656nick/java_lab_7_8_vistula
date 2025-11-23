package animals;

public class Mammal extends Animal {
    private String furColor;

    public Mammal() {
        super();
        this.furColor = "unknown";
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (mammal) is eating food");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (mammal) makes some sound");
    }

    public void run() {
        System.out.println(getName() + " is running");
    }

    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }

    @Override
    public String toString() {
        return "Mammal{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", furColor='" + furColor + '\'' +
                '}';
    }
}
