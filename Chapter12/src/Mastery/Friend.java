package Mastery;

/**
 * Friend class.
 */

import java.io.*;

public class Friend implements ComparableNames, Serializable {
	private String firstName;
	private String lastName;
	private String telephone;
	private String email;
	
	/**
	 * constructor
	 * pre: none
	 * post: A Friend object has been created. A first and last name, 
	 * telephone number, and email address is required.
	 */
	public Friend(String fName, String lName, String tele, String eAddress) {
		firstName = fName;
		lastName = lName;
		telephone = tele;
		email = eAddress;
	}
	

	/**
	 * constructor
	 * pre: none
	 * post: A Friend object has been created with just a name.
	 */
	public Friend(String fName, String lName) {
		firstName = fName;
		lastName = lName;
		telephone = "";
		email = "";
	}


	/** 
	 * Returns the first and last name of friend.
	 * pre: none
	 * post: The first and last name have been returned.
	 */
	private String firstAndLast() {
		return(firstName + " " + lastName);
	}
	
	
	/** 
	 * Returns the last name of friend.
	 * pre: none
	 * post: The last name has been returned.
	 */
	public String getLast() {
		return(lastName);
	}


	/** 
	 * Returns the first name of friend.
	 * pre: none
	 * post: The first name has been returned.
	 */
	public String getFirst() {
		return(firstName);
	}


	/** 
	 * Displays a friend last name first.
	 * pre: none
	 * post: Friend data has been displayed, last name first.
	 */
	public String displayByLast() {
		String friendString;

		friendString = lastName + ", " + firstName + "\n";
		friendString = friendString + telephone + "\n";
		friendString = friendString + email + "\n";
	 	return(friendString);
	 }


	/** 
	 * Displays a friend first name first.
	 * pre: none
	 * post: Friend data has been displayed, first name first.
	 */
	public String displayByFirst() {
		String friendString;

		friendString = firstName + " " + lastName + "\n";
		friendString = friendString + telephone + "\n";
		friendString = friendString + email + "\n";
	 	return(friendString);
	}


	/** 
	 * Determines if the object is equal to another
	 * Friend object.
	 * pre: f is a Friend object.
	 * post: true has been returned if the objects have 
	 * the same last and first names. false has been returned otherwise.
	 */
	public boolean equals(Object f) {
		Friend testObj = (Friend)f;
		
		return(testObj.firstAndLast().equals(this.firstAndLast()));
	}


	/** 
	 * Determines if object f is alphabetically before, the same, 
	 * or alphabetically after this Friend object.
	 * pre: f is a Friend object
	 * post: -1 has been returned if f comes alphabetically after 
	 * this Friend, 0 has been returned if they are the same,
	 * and 1 has been returned if f comes alphabetically before this Friend.
	 */
	public int compareToFirstName(Object f) {
		Friend testObj = (Friend)f;
		
	 	return(firstName.compareToIgnoreCase(testObj.getFirst()));
	}


	/** 
	 * Determines if object f is alphabetically before, the same, 
	 * or alphabetically after this Friend object.
	 * pre: f is a Friend object
	 * post: -1 has been returned if f comes alphabetically after 
	 * this Friend, 0 has been returned if they are the same,
	 * and 1 has been returned if f comes alphabetically before this Friend.
	 */
	public int compareToLastName(Object f) {
		Friend testObj = (Friend)f;
		
	 	return(lastName.compareToIgnoreCase(testObj.getLast()));
	}


	/** 
	 * Returns a String that represents the Friend object.
	 * pre: none
	 * post: A string representing the Friendobject has 
	 * been returned.
	 */
	public String toString() {
		String friendString;

		friendString = firstName + " " + lastName + "\n";
		friendString = friendString + telephone + "\n";
		friendString = friendString + email + "\n";
	 	return(friendString);
	}
}
