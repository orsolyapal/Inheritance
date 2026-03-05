class Feluliras{
	public static void main(String[] args){
		Worker elsoDolgozo = new Worker();
		elsoDolgozo.name = "Hugó";
		elsoDolgozo.age = 23;
		elsoDolgozo.setSalary();
		System.out.println("Első dolgozónk: " + elsoDolgozo.name + "("+ elsoDolgozo.age + ") Fizetés: " + elsoDolgozo.salary);
		
		
		Engineer elsoMernok = new Engineer();
		elsoMernok.name = "Jenő";
		elsoMernok.age = 34;
		elsoMernok.setSalary();
		System.out.println("Első mérnökünk: " + elsoMernok.name + "("+ elsoMernok.age + ") Fizetés: " + elsoMernok.salary);
	}
}

class Worker {
	String name;
	int age;
	double salary;
	
	public void setSalary(){
		this.salary = 500000;
	}
}

class Engineer extends Worker {
	
	@Override
	public void setSalary() {
		this.salary = 550000;
	}
}
