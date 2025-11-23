package animals;

public class Fish extends Animal {
    private String waterType;

    public Fish() {
        super();
        this.waterType = "unknown";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (fish) is eating planktons and SpongeBob");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (fish) is silent (bloop bloop bloop)");
    }

    public void swim() {
        System.out.println(getName() + " is swimming");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    @Override
    public String toString() {
        return "Fish{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", waterType='" + waterType + '\'' +
                '}';
    }
}
