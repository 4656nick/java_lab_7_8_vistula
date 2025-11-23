package animals;

public class Dog extends Mammal implements AnimalBehavior{
    private String breed;

    public Dog() {
        super();
        this.breed = "mixed";
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name, "unknown");
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (dog) is eating dog food and kielbasa");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (dog) barks: woof woof!!!");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " (dog) is sleeping in its bed");
    }

    @Override
    public void move() {
        System.out.println("Dog runs");
    }

    public void fetch() {
        System.out.println(getName() + " is fetching the ball");
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", furColor='" + getFurColor() + '\'' +
                ", breed='" + breed + '\'' +
                '}';
    }
}
