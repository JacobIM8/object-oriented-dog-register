package realhw5;

public class HouseCat extends Cat {
	private CType type;
	public HouseCat() {
		this.type = CType.SHORTHAIR;
	}
	public HouseCat(String aN, double aW,Mood mood, CType type) {
		super(aN,aW,mood);
		setType(type);
		
	}
	public void setType(CType type) {
		if(type != null) {
			this.type = type;
		}else {
			this.type = CType.SHORTHAIR;
		}
	}
	public CType getType() {
		return this.type;
	}
	public boolean equals(HouseCat other) {
		return other != null && super.equals(other) && this.type.equals(other.getType());
	}
	public String toString() {
		return super.toString() + "\n" + "type: " + this.type;
	}
}
