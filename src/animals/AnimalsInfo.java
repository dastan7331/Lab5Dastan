package animals;

public class AnimalsInfo {
    static void main(String[] args) {
        Animals animals = new Animals();

        Animals cat = new Cat();
        cat.AnimalsSound();

        Animals cow = new Cow();
        cow.AnimalsSound();

        Animals dog= new Dog();
        dog.AnimalsSound();
    }
}