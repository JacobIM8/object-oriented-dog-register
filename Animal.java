package realhw5;

public class Animal {

	private String name;
	private double weight;
	
	public Animal() {
		this.name = "none";
		this.weight = 1;
	}
	public Animal(String aN, double aW) {
		this.setName(aN);
		this.setWeight(aW);
	}
	
	public void setName(String aN) {
		if(aN != null) {
			this.name = aN;
		}else {
			this.name = "none";
		}
	}
	public void setWeight(double aW) {
		if(aW > 0) {
			this.weight = aW;
		} else {
			this.weight = 1;
		}
	}
	
	public String getName() {
		return this.name;
	}
	public double getWeight() {
		return this.weight;
	}
	
	public boolean equals(Animal other) {
		return other != null && this.name.equals(other.getName()) && this.weight == other.weight;
	}
	public String toString() {
		return "name: " + this.name + "\n" + "weight: " + this.weight;
	}
}
