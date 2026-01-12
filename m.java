// Parent class
class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void makeSound() {
        System.out.println("The animal makes a sound");
    }
}

// Child class Dog
class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public void makeSound() {
        System.out.println("The dog barks");
    }
}

// Child class Cat
class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    public boolean getIsIndoor() {
        return isIndoor;
    }

    @Override
    public void makeSound() {
        System.out.println("The cat meows");
    }
}

// Main class
public class InheritanceDemo {
    public static void main(String[] args) {

        // Animal object
        Animal a = new Animal("Generic Animal", 5);
        a.makeSound();
        System.out.println("Name: " + a.getName());
        System.out.println("Age: " + a.getAge());
        System.out.println();

        // Dog object
        Dog d = new Dog("Buddy", 3, "Labrador");
        d.makeSound();
        System.out.println("Name: " + d.getName());
        System.out.println("Age: " + d.getAge());
        System.out.println("Breed: " + d.getBreed());
        System.out.println();

        // Cat object
        Cat c = new Cat("Kitty", 2, true);
        c.makeSound();
        System.out.println("Name: " + c.getName());
        System.out.println("Age: " + c.getAge());
        System.out.println("Indoor Cat: " + c.getIsIndoor());
    }
}
