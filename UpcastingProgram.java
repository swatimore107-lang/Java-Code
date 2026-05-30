package datatypes;

class Animal {
	void animalbarking() {
		System.out.println("Barking all animals");
	}
}

class PetAnimals extends Animal {
	void animalbarking() {
		System.out.println("Barking only pet animals");
	}

	void eating()

	{
		System.out.println("Eating food");
	}
}

class WildAnimals extends Animal {
		void animalbarking() {
			System.out.println("Barking only wild animals");
		}

	}

	public class UpcastingProgram {

		public static void main(String[] args) {
			// TODO Auto-generated method stub

			Animal myanimal = new WildAnimals();
			myanimal.animalbarking();
//print only subclass method of object
		}

	}

