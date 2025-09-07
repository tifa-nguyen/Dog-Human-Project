import java.util.InputMismatchException;
import java.util.Scanner;

public class Project3 {
	static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		// Ask user input for how many Humans.
		System.out.print("Please enter the number of Humans: ");
		int humanNum = userinput();
		System.out.print("\n");
		
		Human[] humans = new Human[humanNum];	// Create array of Human class.
		
		for (int i = 0; i < humanNum; i++) {
			// Ask the name of the Human and set to the array.
			System.out.print("Please enter the name of Human " + (i + 1) + ": ");
			String nameHuman = scan.next();
			Human tempHuman = new Human();
			tempHuman.setNumHumans(humanNum);
			tempHuman.setName(nameHuman);
			tempHuman.setDogs();
			humans[i] = tempHuman;
		}
				
		/* Enter into loop.
		* Inside loop, call the toString() method of all the Humans and display all of the
		* attributes of the humans that will also call the toString methods of their dogs. */
		while (true) {
			String anotherHuman = "";
			do {
				for (int i = 0; i < humanNum; i++) {	// Print human stats.
					System.out.println("Human " + (i + 1) + " Stats:");
					System.out.println(humans[i].toString());
				}
				System.out.println("Which human do you wish to do something with?"); // Start loop asking for user choices.
				for (int i = 0; i < humanNum; i++) {	// Lists all of the humans created so the user can select.
					System.out.println("[ " + i + " ]: " + humans[i].getName());
				}
				System.out.println("[ 95 ] Do nothing today");
				System.out.println("[ 99 ] Quit the program");
				System.out.print("Option: ");
				int humanSelect = userinput();
				
				switch (humanSelect) {
					case 95:	// User option to do nothing.
						System.out.println("Passing the time.\n");
						for (int i = 0; i < humanNum; i++) {
							Human tempHuman = new Human();
							tempHuman = humans[i];
							tempHuman.passTheTime();
							humans[i] = tempHuman;
						}
						break;
					case 99:	// User option to quit the program.
						System.out.println("Ending program.");
						System.exit(0);
					default:
						Human tempHuman = new Human();
						tempHuman = humans[humanSelect];
						
						int menuSelect;
							
						System.out.println("What would you like " + tempHuman.getName() + " to do?");	// Menu to select dog methods.
						System.out.println("[ 1 ] Walk the dogs     | + Fun");
						System.out.println("[ 2 ] Feed the dogs     | - Hunger");
						System.out.println("[ 3 ] Bathe the dogs    | + Cleanliness");
						System.out.println("[ 4 ] Buy 1 bag of food | - $15");
						System.out.println("[ 5 ] Pass the time     | + $25");
						System.out.println("[ 0 ] Quit the program");
						System.out.print("Option: ");
						menuSelect = userinput();
						
						switch (menuSelect) {	// The switch case to call the methods to interact with the dogs.
							case 1: tempHuman.walks(); break;
							case 2: tempHuman.feeds(); break;
							case 3: tempHuman.bathes(); break;
							case 4: tempHuman.buysFood(); break;
							case 5: tempHuman.passTheTime(); System.out.println(tempHuman.getName() + " did nothing.\n"); break;
							case 0: System.out.println("Ending the program."); System.exit(0);
							default: System.out.println("This is not a valid option. Please select again."); break;
						}
					}
				System.out.println("Would you like to select another human?");
				System.out.println("[ Y ] Yes");
				System.out.println("[ N ] No");
				anotherHuman = scan.next();
				}
				while (anotherHuman.equalsIgnoreCase("Y"));
				for (int i = 0; i < humanNum; i++) {
					Human tempHuman = new Human();
					tempHuman = humans[i];
					tempHuman.passTheTime();
					humans[i] = tempHuman;
				}
			}
			
//			scan.close();
				/*
				 * The scan.close() is disabled because an exception is thrown for IllegalStateException.
				 * This happens when the user enters 95 when they are asked for the first time
				 * which human they want to do something with. 95 will run passTheTime, and then it goes straight to the
				 * scan.close(). When the scan.close is disabled, the program runs as intended while going through the menus properly.
				 */
	}
	
	public static int userinput() {	// Validate if user input was a valid number.
		while (true) {
			try {
				return scan.nextInt();
			}
			catch (InputMismatchException e) {
				scan.next();
				System.out.print("That's not a number. Please try again: ");
			}
		}
	}
}
 