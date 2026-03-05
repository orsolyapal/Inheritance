public class Orokles {
    public static void main(String[] args) throws Exception {
        Person person = new Person();
        person.name = "Jonatán";
        person.age = 34;
        System.out.println("Jonatán neve: " + person.name);
        System.out.println("Jonatán életkora: " + person.age);

        Worker worker = new Worker();
        worker.name = "Sanyi";
        worker.age = 40;
        worker.role = "meós";
        worker.salary = 550000;
        System.out.println("Sanyi neve: " + worker.name);
        System.out.println("Sanyi kora: " + worker.age);
        System.out.println("Sanyi beosztása: " + worker.role);
        System.out.println("Sanyi fizetése: " + worker.salary);

        Worker workerJulitol = new Worker();
        System.out.println(workerJulitol.name);
        System.out.println(workerJulitol.age);

        Worker workerThird = new Worker("András", 56);
        System.out.println(workerThird.name);
        System.out.println(workerThird.age);
    }
}


class Person {
    String name;
    int age;

    Person(){
        name = "Juli";
        age = 50;
    }
    
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Worker extends Person {
    String role;
    int salary;

    Worker(){
        super();
    }

    Worker(String name, int age){
        super(name, age);
    }
}

