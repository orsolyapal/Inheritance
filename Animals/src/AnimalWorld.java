public class AnimalWorld {
    public static void main(String[] args) throws Exception {
        Animal firstAnimal = new Animal("ANIMAL", "white", 30);
        System.out.println("Az első állatunk: " 
            + firstAnimal.name + " " 
            + firstAnimal.color + " " 
            + firstAnimal.weight);
        firstAnimal.makingSound();
        firstAnimal.moving();

        Sparrow firstBird = new Sparrow("Whilliam", "black", 0.5);
        System.out.println("Az első verebünk: " 
            + firstBird.name + " " 
            + firstBird.color + " " 
            + firstBird.weight);
        firstBird.makingSound();
        firstBird.moving();

        Dog firstDog = new Dog("Charles", "yellow", 8);
        System.out.println("Az első kutyánk: "
            + firstDog.name + " " 
            + firstDog.color + " " 
            + firstDog.weight);
        firstDog.makingSound();
        firstDog.moving();
    }
}
