package automationStore;

import java.util.Random;

public class myData {
	String [] firstName = {"Baraa","Emad","Adnan","Raed"};
	String [] lastName = {"Sharief","Ashraf","Sosi","Ehab"};
	Random rand = new Random();
	
	int randomFirstName = rand.nextInt(firstName.length);
	int randomLastName = rand.nextInt(lastName.length);
	int numberForEmail = rand.nextInt(9000);
	String domain = "@gmail.com";
	String theEmail = firstName[randomFirstName]+lastName[randomLastName]+numberForEmail+domain;
	String thePass = lastName[randomLastName]+firstName[randomFirstName]+"@!";
	String theLoginName = firstName[randomFirstName]+lastName[randomLastName]+numberForEmail;
	String actualMessage = "Your Account Has Been Created!";
	String LoginMessage = "Welcome back "+firstName[randomFirstName];

	



}
