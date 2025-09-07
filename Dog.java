import java.util.Random;

public class Dog {
	private String dogName;
	private int hunger;
	private int fun;
	private int cleanliness;
	private int loyalty;
	
	public Dog() {	// Constructor to create and initialize the attributes.
		this.setHunger(0);
		this.setFun(0);
		this.setCleanliness(0);
		this.setLoyalty(0);
		setStats();
	}
	
	public void setStats() {	// Method to randomly set the stats of the dogs between 1 and 100.
		Random rand = new Random();
		int min = 1;
		int max = 100;
		setHunger(rand.nextInt(max - min) + 1);
		setFun(rand.nextInt(max - min) + 1);
		setCleanliness(rand.nextInt(max - min) + 1);
		setLoyalty(rand.nextInt(max - min) + 1);
	}
	
	private void validStats() {	// Method to validate the stats are not over 100 or under 0.
		if (this.hunger > 100) {
			setHunger(100);
		} 
		else if (this.hunger < 0) {
			setHunger(0);
		}
		if (this.fun > 100) {
			setFun(100);
		}
		else if (this.fun < 0) {
			setFun(0);
		}
		if (this.cleanliness > 100) {
			setCleanliness(100);
		}
		else if (this.cleanliness < 0) {
			setCleanliness(0);
		}
		if (this.loyalty > 100) {
			setLoyalty(100);
		}
		else if (this.loyalty < 0) {
			setLoyalty(0);
		}
	}
	
	private void changeLoyalty(boolean positive) {	// Private method to increase or decrease loyalty.
		Random rand = new Random();
		if (positive) {
			loyalty += rand.nextInt(5) + 1;
		}
		else {
			loyalty -= rand.nextInt(5) + 1;
		}
	}
	
	public String toString() {	// toString method to display the dog's stats.
		validStats();
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append("    [ Name: " + getName() + " | Hunger: " + getHunger() + " | Fun: " + getFun() + " | Cleanliness: " + getCleanliness() + " | Loyalty: " + getLoyalty() + " ]");
		return stringLoop.toString();
	}
	
	public void dogLoyalty(boolean positive) {	// Method to interact with the private loyalty method.
		changeLoyalty(positive);
	}
	
	// Setters and getters.
	public String getName() {
		return dogName;
	}
	
	public void setName(String dogName) {
		this.dogName = dogName;
	}
	
	public int getHunger() {
		return hunger;
	}
	
	public void setHunger (int hunger) {
		this.hunger = hunger;
	}

	public int getFun() {
		return fun;
	}

	public void setFun(int fun) {
		this.fun = fun;
	}

	public int getCleanliness() {
		return cleanliness;
	}

	public void setCleanliness(int cleanliness) {
		this.cleanliness = cleanliness;
	}

	public int getLoyalty() {
		return loyalty;
	}

	public void setLoyalty(int loyalty) {
		this.loyalty = loyalty;
	}
}