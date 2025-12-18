package realhw5;

public class AnimalCollection {
	public static final int DEF_SIZE = 100;

	private Animal[] animals;

	public AnimalCollection() {
		animals = new Animal[DEF_SIZE];
	}

	public void addAnimal(Animal animal) {
		if (animal == null) {
			System.out.println("sorry could not add");
			return;
		}
		if (animals[animals.length - 1] != null) {
			System.out.println("sorry list full");
			return;
		}
		for (int i = 0; i < animals.length; i++) {
			if (animals[i] == null) {
				animals[i] = animal;
				break;
			}
		}
	}

	public void removeAnimal(Animal animal) {
		if (animal == null) {
			System.out.println("sorry not valid animal");
			return;
		}
		if (animals[0] == null) {
			System.out.println("sorry list empty");
			return;
		}
		for (int i = 0; i < animals.length; i++) {
			if (animals[i] != null && animals[i].equals(animal)) {
				for (int j = i; j < animals.length - 1; j++) {
					animals[j] = animals[j + 1];
				}
				animals[animals.length - 1] = null;
				break;
			}
		}
	}

	public void printAnimals() {
		System.out.println("--- Animal List ---");
		for (Animal animal : animals) {
			if (animal != null) {
				System.out.println(animal);
			}
		}
	}
}

