package datatypes;

class One {
	void add() {
		System.out.println("Addition");
	}
}

class Two extends One {
	void add() {
		System.out.println("Substraction");
	}
}

class Three extends Two {
	void add() {
		System.out.println("Substraction");
	}
}

public class ClassTypecasting2 {

	public static void main(String[] args) {
// Upcasting
		Two o2 = new Three();// Implicitly
		o2.add();
		One o1 = new Two();
		o1.add();

		Two oo2 = (Two) new Three();// explicitly
		o2.add();

		// downcasting
		Three o3 = (Three) o2;
		o3.add();
		
		

	}

}
