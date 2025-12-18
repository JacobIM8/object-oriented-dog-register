package realhw5;

public class Cat extends Animal{
	 private Mood mood;
	 
	 public Cat() {
		 this.mood = Mood.SLEEPY;
	 }
	 
	 public Cat(String aN, double aW, Mood mood) {
		 super(aN, aW);
		 this.setMood(mood);
	 }
	 
	 public void setMood(Mood mood) {
		 if (mood != null) {
			 this.mood = mood;
		 }else {
			 this.mood = Mood.SLEEPY;
		 }
	 }
	 public Mood getMood() {
		 return this.mood;
	 }
	 
	 public boolean equals(Cat other) {
		 return other != null && super.equals(other) && this.mood.equals(other.getMood());
	 }
	 public String toString() {
		 return super.toString() + "\n" + "mood: " + this.mood;
	 }
}
