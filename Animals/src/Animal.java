public class Animal {
    String name;
    String color;
    double weight;

    Animal(String name, String color, double weight){
        this.name = name;
        this.color = color;
        this.weight = weight;
    }

    public void makingSound(){
        System.out.println("SHHHHHHHHH");
    }

    public void moving(){
        System.out.println("I'm an animal. I'm moving.");
    }
}
