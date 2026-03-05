class Company{
	public static void main(String[] args){
		Worker gezaWrk = new Worker();
		gezaWrk.setSalary();
		System.out.println(gezaWrk.name + " " + gezaWrk.salary);
		
		Engineer gezaEng = new Engineer();
		gezaEng.name = " Géza ";
		gezaEng.setSalary();
		System.out.println(gezaEng.name);
	}
}

class Worker {
	String name;
	double salary;
	
	public void setSalary() {
		salary = 400000;
	}
}

class Engineer extends Worker {
	
	public void setSalary() {
		super.setSalary();
		salary *= 1.1;
	}
}
