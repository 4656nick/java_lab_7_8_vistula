package animals;

public class Pigeon extends Bird implements AnimalBehavior {
    private String species;

    public Pigeon() {
        super();
        this.species = "unknown species";
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "grey");
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (pigeon) is eating sunflower seeds");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (pigeon) is making noise: kurlyk kurlyk");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " (pigeon) is sleeping on a tree");
    }

    @Override
    public void move() {
        System.out.println("Pigeon flies");
    }

    public void deliverMessage() {
        System.out.println(getName() + " the pigeon is delivering a message");
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String toString() {
        return "Pigeon{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", featherColor='" + getFeatherColor() + '\'' +
                ", species='" + species + '\'' +
                '}';
    }
}
