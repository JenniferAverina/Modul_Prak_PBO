package pertemuan4;

import pertemuan4.Alive;
import pertemuan4.Animal;
import pertemuan4.Gender;

public class Duck extends Animal {
    public Duck(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    public String printSound() {
        return "KwekKwek";
    }

    @Override
    public String move() {
        return "duck is swimming";
    }

    public String move(int jarak) {
        return "The Duck name " + name + "swims for " + jarak + " meter";
    }

    @Override
    public String printData() {
        return "Duck: " + super.printData();
    }
}