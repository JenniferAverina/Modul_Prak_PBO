package pertemuan4;

import pertemuan4.Alive;
import pertemuan4.Cat;
import pertemuan4.Dog;
import pertemuan4.Horse;
import pertemuan4.Duck;
import pertemuan4.Gender;

public class main {
    public static void main(String[] args) {
        Cat kucing = new Cat("bobon", 8, "whiskas", Gender.MALE, Alive.ALIVE);
        System.out.println(kucing.printData());
        System.out.println(kucing.printSound());
        System.out.println(kucing.move());
        System.out.println(kucing.move(10)); //yg ada jaraknya
        Dog anjing = new Dog("stella", 12, "wet food", Gender.FEMALE, Alive.ALIVE);
        System.out.println(anjing.printData());
        Duck bebek = new Duck("alex", 10, "pelet bebek", Gender.MALE, Alive.DEAD);
        System.out.println(bebek.printData());
        Horse kuda = new Horse("nicole", 15, "meat", Gender.FEMALE, Alive.DEAD);
        System.out.println(kuda.printData());
    }
}
