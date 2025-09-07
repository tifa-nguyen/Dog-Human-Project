import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class Human {
	private Dog[] dogs;
	private String humanName;
	private int humanNum;
	private int dogNum;
	private int money;
	private int dogfood;
	
	public Human() {	// Constructor initializing each human with some money and some dog food.
		this.money = 100;
		this.dogfood = 10;
	}
	
	public String toString() {	// toString to output the human's name, money, dog food, and dog stats.
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append("Name:      " + this.humanName + "\n");
		stringLoop = stringLoop.append("Money:   $ " + this.money + "\n");
		stringLoop = stringLoop.append("Dog Food:  " + this.dogfood + " bags\nDog Stats:\n");
		for (int i = 0; i < this.dogNum; i++)
		{
			stringLoop = stringLoop.append(dogs[i].toString() + "\n");
		}
		return stringLoop.toString();
	}

	static Scanner scan = new Scanner(System.in);
	
	public void setDogs() {
		// Ask how many Dogs the Human will have.
		System.out.print("How many dogs will " + getName() + " have? ");
		this.dogNum = userinput();
		
		this.dogs = new Dog[dogNum];
		
		for (int i = 0; i < dogNum; i++)
		{
			// Ask the name of the Dogs.
			System.out.print("What is the name of Dog " + (i + 1) + " for " + getName() + "? ");
			String nameDog = scan.next();
			Dog tempDog = new Dog();
			tempDog.setName(nameDog);
			dogs[i] = tempDog;
		}
		System.out.print("\n");
	}
		
	public static int userinput() {	// Validate user input is a valid number.
		while (true) {
			try
			{
				return scan.nextInt();
			}
			catch (InputMismatchException e)
			{
				scan.next();
				System.out.print("That's not a number. Please try again: ");
			}
		}
	}
	
	public void walks() { // Method to walk the dogs. Will increase fun and hunger while decreasing cleanliness and loyalty.
		for (int i = 0; i < dogNum; i++)
		{
			Random rand = new Random();
			Dog tempDog = new Dog();
			tempDog = dogs[i];
			int hunger = tempDog.getHunger();
			int fun = tempDog.getFun();
			int cleanliness = tempDog.getCleanliness();
			hunger += rand.nextInt(15) + 1;
			fun += rand.nextInt(15) + 1;
			cleanliness -= rand.nextInt(15) + 1;
			boolean positive = false;
			tempDog.setHunger(hunger);
			tempDog.setFun(fun);
			tempDog.setCleanliness(cleanliness);
			tempDog.dogLoyalty(positive);
			dogs[i] = tempDog;
			System.out.println(getName() + " walked the dogs.\n");
		}
	}
	
	public void feeds() {	// Method to feed the dogs. Will increase fun and loyalty while decreasing hunger and cleanliness.
		if (this.dogfood > 0) {
			this.dogfood -= 1;
			for (int i = 0; i < dogNum; i++)
			{
				Random rand = new Random();
				Dog tempDog = new Dog();
				tempDog = dogs[i];
				int hunger = tempDog.getHunger();
				int fun = tempDog.getFun();
				int cleanliness = tempDog.getCleanliness();
				hunger -= rand.nextInt(15) + 1;
				fun += rand.nextInt(15) + 1;
				cleanliness -= rand.nextInt(15) + 1;
				boolean positive = true;
				tempDog.setHunger(hunger);
				tempDog.setFun(fun);
				tempDog.setCleanliness(cleanliness);
				tempDog.dogLoyalty(positive);
				dogs[i] = tempDog;
				System.out.println(getName() + " fed the dogs.\n");
			}
		}
		else {
			System.out.println("There is no food to feed the dogs with.\n");
		}
	}
	
	public void bathes() {	// Method to bathe the dogs. Will increase cleanliness and decrease loyalty.
		for (int i = 0; i < dogNum; i++)
		{
			Random rand = new Random();
			Dog tempDog = new Dog();
			tempDog = dogs[i];
			int fun = tempDog.getFun();
			int cleanliness = tempDog.getCleanliness();
			fun -= rand.nextInt(15) + 1;
			cleanliness += rand.nextInt(15) + 1;
			boolean positive = false;
			tempDog.setFun(fun);
			tempDog.setCleanliness(cleanliness);
			tempDog.dogLoyalty(positive);
			dogs[i] = tempDog;
			System.out.println(getName() + " bathed the dogs.\n");
		}
	}

	public void buysFood() {	// Method to buy a bag of dog food and spend money.
		this.money -= 15;
		this.dogfood += 1;
		System.out.println(getName() + " bought 1 bag of dog food.\n");
	}
	
	public void passTheTime() {	// Method to pass the time and earn money while the dogs have a
		this.money += 25;		// decrease in fun and loyalty while an increase in hunger.
		for (int i = 0; i < dogNum; i++)
		{
			Random rand = new Random();
			Dog tempDog = new Dog();
			tempDog = dogs[i];
			int hunger = tempDog.getHunger();
			int fun = tempDog.getFun();
			hunger += rand.nextInt(15) + 1;
			fun -= rand.nextInt(15) + 1;
			boolean positive = false;
			tempDog.setHunger(hunger);
			tempDog.setFun(fun);
			tempDog.dogLoyalty(positive);
			dogs[i] = tempDog;
		}
	}
	
	// Setters and getters
	public void setNumHumans(int humanNum) {
		this.humanNum = humanNum;
	}
	
	public int getNumHumans() {
		return humanNum;
	}
	
	public void setName(String humanName) {
		this.humanName = humanName;
	}
	
	public String getName() {
		return humanName;
	}
}