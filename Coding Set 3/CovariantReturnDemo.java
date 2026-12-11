public class CovariantReturnDemo {
    static class Animal {
        Animal reproduce() { return new Animal(); }
        String describe(String detail) { return "Animal: " + detail; }
        String describe(int age) { return "Animal age: " + age; }
    }
    static class Dog extends Animal {
        @Override Dog reproduce() { return new Dog(); }
    }
    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animalReference = dog;
        Animal animalChild = animalReference.reproduce();
        Dog dogChild = dog.reproduce();
        System.out.println("Animal reference returned: " + animalChild.getClass().getSimpleName());
        System.out.println("Dog reference returned: " + dogChild.getClass().getSimpleName());
        System.out.println(dog.describe("friendly"));
        System.out.println(dog.describe(4));
    }
}
 