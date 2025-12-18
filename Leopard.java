package realhw5;

public class Leopard extends Cat {
	private int spots;
	
	public Leopard() {
		this.spots = 1;
	}
	public Leopard(String aN, double aW, Mood mood, int spots) {
		super(aN,aW,mood);
		setSpots(spots);
	}
	public void setSpots(int spots) {
		if(spots > 1) {
			this.spots = spots;
		} else {
			this.spots = 1;
		}
	}
	public int getSpots() {
		return this.spots;
	}
	
	public boolean equals(Leopard other) {
		return other != null && super.equals(other) && this.spots == other.spots;
	}
	public String toString() {
		return super.toString() + "/n" + "number of spots: " + this.spots;
	}
	
}
