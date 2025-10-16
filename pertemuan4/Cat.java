package pertemuan4;

import pertemuan4.Alive;
import pertemuan4.Animal;
import pertemuan4.Gender;
import pertemuan4.Alive;

public class Cat extends Animal {
    public Cat(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive); //ini buat manggil constructor parent ky this.name
    }

    @Override
    public String printSound() {
        return "Meong";
    }

    @Override
    public String move() {
        return "cat is walking";
    }

    public String move(int jarak) { //ini namanya konsep overloading soalnya NAMA SAMA, PARAMETER BEDA
        return "The Cat name " + super.name + "walk for " + jarak + " meter"; //pake super buat akses anggota kelas induk
    }

    @Override
    public String printData() {
        return "Cat: " + super.printData();
    }
}
