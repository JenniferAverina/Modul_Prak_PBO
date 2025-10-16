package pertemuan4;

public abstract class Animal {
    protected String name;
    protected int age;
    protected String food;
    protected Gender gender;
    protected Alive alive;

    public Animal(String name, int age, String food, Gender gender, Alive alive) {
        this.name = name;
        this.age = age;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    public String printSound() {
        return "*";
    }

    public boolean isAlive() {
        return this.alive == alive.ALIVE;
    }

    public String move() {
        return "?";
    }

    public String printData() {
        return "nama: " + name + ", age: " + age + ", food: " + food + ", gender: " + gender + ", isAlive: " +  alive;
    }
}