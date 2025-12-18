package realhw5;

public class DomesticDog extends Dog{
DType type;
public DomesticDog() {
	this.type = DType.RETRIEVER;
}
public DomesticDog(String aN, double aW, int EL, DType type) {
	super(aN, aW, EL);
	setType(type);
}
public void setType(DType type) {
	if(type != null) {
		this.type = type;
	}else {
		this.type = DType.RETRIEVER;
	}
}
public DType getType() {
	return this.type;
}
public boolean equals(DomesticDog other) {
	return other != null && super.equals(other) && this.type.equals(other.getType());
}
public String toString() {
	return super.toString() + "\n" + "type: " + this.type;
}
}
