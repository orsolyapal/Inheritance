public class Dog extends Animal{
    Dog(String name, String color, double weight){
        super(name, color, weight);
    }

    @Override
    public void makingSound() {
        System.out.println("Wuff, wuff!!!");
    }

    @Override
    public void moving() {
        System.out.println("I'm a Dog, I'm Running!!!");
    }
}
