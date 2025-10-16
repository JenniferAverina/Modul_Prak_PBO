package pertemuan4;

import pertemuan4.Alive;
import pertemuan4.Animal;
import pertemuan4.Gender;

public class Horse extends Animal {
    public Horse(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    public String printSound() {
        return "Yiha";
    }

    @Override
    public String move() {
        return "horse is running";
    }

    public String move(int jarak) {
        return "The Horse name " + name + "running for " + jarak + " meter";
    }

    @Override
    public String printData() {
        return "Horse: " + super.printData();
    }
}