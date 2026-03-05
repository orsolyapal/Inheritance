public class Sparrow extends Animal{
    Sparrow(String name, String color, double weight){
        super(name, color, weight);
    }

    @Override
    public void makingSound(){
        System.out.println("Chip-chip-chip...");
    }

    @Override
    public void moving(){
        System.out.println("I'm a sparrow, I'm jumping.");
    }
}
