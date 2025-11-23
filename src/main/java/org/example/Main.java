package org.example;
import animals.*;

public class Main {
    static void main() {
        Animal[] animals = new Animal[6];

        animals[0] = new Dog();
        animals[1] = new Dog("Buddy", 3, 12.5, "brown", "Beagle");

        animals[2] = new Pigeon("Sky", 1, 0.3, "grey", "Rock pigeon");
        animals[3] = new Pigeon("Wolt_Messenger", "Homing pigeon");

        animals[4] = new Blowfish("Puffy", 2, 1.1, "salt water", 5);
        animals[5] = new Blowfish("Toxic", 10);

        for (int i = 0; i < animals.length; i++) {
            System.out.println();
            System.out.println(animals[i].toString());
            animals[i].eat();
            animals[i].getVoice();

            if (animals[i] instanceof Dog) {
                Dog d = (Dog) animals[i];
                d.run();
                d.fetch();
            } else if (animals[i] instanceof Pigeon) {
                Pigeon p = (Pigeon) animals[i];
                p.fly();
                p.deliverMessage();
            } else if (animals[i] instanceof Blowfish) {
                Blowfish b = (Blowfish) animals[i];
                b.swim();
                b.puffUp();
            }
            System.out.println();
        }

        for (Animal a : animals) {
            a.move();
            AnimalName.name(a.getName());
        }
        System.out.println();

        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = new Dog("Rex", "German Shepherd");
        behaviors[1] = new Pigeon("Postman", "Homing pigeon");
        behaviors[2] = new Blowfish("Spike", 8);

        for (int i = 0; i < behaviors.length; i++) {
            behaviors[i].sleep();
        }
    }
}
