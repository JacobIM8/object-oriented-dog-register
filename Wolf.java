package realhw5;

public class Wolf extends Dog{
private String PLN;
public Wolf() {
	this.PLN = "none";
}
public Wolf(String aN, double aW, int EL, String PLN) {
	super(aN,aW,EL);
	setPLN(PLN);
}
public void setPLN(String PLN) {
	if(PLN != null) {
		this.PLN = PLN;
	}else {
		this.PLN = "none";
	}
}
public String getPLN() {
	return this.PLN;
}
public boolean equals(Wolf other) {
	return other != null && super.equals(other) && this.PLN.equals(other.getPLN());
}
public String toString() {
	return super.toString() + "\n" +"pack leader name: " + this.PLN;
}
}
