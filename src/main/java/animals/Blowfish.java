package animals;

public class Blowfish extends Fish implements AnimalBehavior {
    private int toxicityLevel;

    public Blowfish() {
        super();
        this.toxicityLevel = 0;
    }

    public Blowfish(String name, int age, double weight, String waterType, int toxicityLevel) {
        super(name, age, weight, waterType);
        this.toxicityLevel = toxicityLevel;
    }

    public Blowfish(String name, int toxicityLevel) {
        super(name, "salt water");
        this.toxicityLevel = toxicityLevel;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (blowfish) is biting small sea creatures");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (blowfish) does not produce sounds (bloop bloop bloop)");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " (blowfish) is resting");
    }

    @Override
    public void move() {
        System.out.println("Blowfish swims");
    }

    public void puffUp() {
        System.out.println(getName() + " inflates to scare enemies!");
    }

    public int getToxicityLevel() { return toxicityLevel; }
    public void setToxicityLevel(int toxicityLevel) { this.toxicityLevel = toxicityLevel; }

    @Override
    public String toString() {
        return "Blowfish{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", waterType='" + getWaterType() + '\'' +
                ", toxicityLevel=" + toxicityLevel +
                '}';
    }
}
