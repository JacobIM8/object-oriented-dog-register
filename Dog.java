package realhw5;

public class Dog extends Animal {
	private int energyLevel;
	
	public Dog() {
		this.energyLevel = 50;
	}
	public Dog(String aN, double aW, int EL) {
		super(aN, aW);
		setEL(EL);
	}
	public void setEL(int EL) {
		if(EL < 100 && EL > 0) {
			this.energyLevel = EL;
		}
		else {
			this.energyLevel = 50;
		}
	}
	public int getEL() {
		return this.energyLevel;
	}
	public boolean equals(Dog other) {
		return other != null && super.equals(other) && this.energyLevel == other.energyLevel;
	}
	public String toString() {
		return super.toString() + "\n" + "energy level: " + this.energyLevel;
				
	}
}
