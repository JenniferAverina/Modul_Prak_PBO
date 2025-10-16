package pertemuan4;

import pertemuan4.Alive;
import pertemuan4.Animal;
import pertemuan4.Gender;

public class Dog extends Animal {
        public Dog(String name, int age, String food, Gender gender, Alive alive) {
            super(name, age, food, gender, alive);
        }

        @Override
        public String printSound() {
            return "Guguk";
        }

        @Override
        public String move() {
            return "dog is walking";
        }

        public String move(int jarak) {
            return "The Dog name " + name + "walk for " + jarak + " meter";
        }

        @Override
        public String printData() {
            return "Dog: " + super.printData();
        }
    }