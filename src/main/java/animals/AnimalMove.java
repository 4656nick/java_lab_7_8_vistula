package animals;

public interface AnimalMove {
    default void move() {
        String className = this.getClass().getSimpleName();
        System.out.println(className + " is moving to somewhere.");
    }
}
