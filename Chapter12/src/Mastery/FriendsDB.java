package Mastery;

/**
 * FriendsDB class.
 */

import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class FriendsDB {
	private ArrayList friends;
	private int numFriends;
		
	/**
	 * constructor
	 * pre: none
	 * post: friends have been loaded from MyFriends file.
	 */
	public FriendsDB() {
		File friendsFile = new File("MyFriends.dat");
		friends = new ArrayList();
		Friend aFriend;
		
		/* Create a new file for friends if one does not exist */
		if (!friendsFile.exists()) {
			try {
				friendsFile.createNewFile();
				System.out.println("There are no friend records in your database.");
			} catch (IOException e) {
				System.out.println("File could not be created.");
    			System.err.println("IOException: " + e.getMessage());
    		}
    		numFriends = 0;
    	} else {	/* load existing friends into array */
			try {
				FileInputStream in = new FileInputStream(friendsFile);
				ObjectInputStream readFriends = new ObjectInputStream(in);
				numFriends = (int)readFriends.readInt();
				if (numFriends == 0) {
					System.out.println("There are no existing friend records in your database.");
				} else {
					for (int i = 0; i < numFriends; i++) {
						aFriend = (Friend)readFriends.readObject();
						friends.add(aFriend);
					}
				}
				readFriends.close();
			} catch (FileNotFoundException e) {
				System.out.println("File could not be found.");
    			System.err.println("FileNotFoundException: " + e.getMessage());
    		} catch (IOException e) {
				System.out.println("Problem with input/output.");
    			System.err.println("IOException: " + e.getMessage());
    		} catch (ClassNotFoundException e) {
				System.out.println("Class could not be used to cast object.");
    			System.err.println("ClassNotFoundException: " + e.getMessage());
    		}
    	}
	}


	/** 
	 * Adds a new friend to the database.
	 * pre: none
	 * post: A friend has been added to the database.
	 */
	public void addFriend() {
		Friend newFriend;
		String fName, lName, tele, eAddress;
		Scanner input = new Scanner(System.in);
		
		System.out.print("First name: ");
		fName = input.nextLine();
		System.out.print("Last name: ");
		lName = input.nextLine();
		System.out.print("Telephone number: ");
		tele = input.nextLine();
		System.out.print("EMail address: ");
		eAddress = input.nextLine();
		
		newFriend = new Friend(fName, lName, tele, eAddress);	//create friend object
		friends.add(newFriend);									//add friend to database
		numFriends += 1;										//increment number of friends
		
		System.out.println("Friend record added.");
	}

	
	/** 
	 * Deletes an existing friend.
	 * pre: none
	 * post: An existing friend has been deleted.
	 */
	public void deleteFriend(String fName, String lName) {
		int friendIndex;
		Friend friendToMatch;
		
	 	friendToMatch = new Friend(fName, lName);
	 	friendIndex = friends.indexOf(friendToMatch);	//retrieve location of account
	 	if (friendIndex > -1) {
	 		friends.remove(friendIndex);				//remove account
	 		System.out.println("Friend record removed.");
	 		numFriends -= 1;							//decrease number of friends
	 	} else {
	 		System.out.println("Friend record does not exist.");
	 	}
	}
	
	
	/** 
	 * Displays a list of friends either by last name or by first.
	 * pre: order is 0 or 1
	 * post: A list of friends has been displayed in order by 
	 * either last name (when order = 0) or first (when order = 1).
	 */
	public void displayFriends(int order) {
		Friend retrievedFriend;
		
		/* sort list of friends and then display */
		if (order == 0) {
			SelectionSorts.sortLast(friends);
			for (int friendData = 0; friendData < friends.size(); friendData++) {
				retrievedFriend = (Friend)friends.get(friendData);
				System.out.println(retrievedFriend.displayByLast());
			}
		} else {
			SelectionSorts.sortFirst(friends);
			for (int friendData = 0; friendData < friends.size(); friendData++) {
				retrievedFriend = (Friend)friends.get(friendData);
				System.out.println(retrievedFriend.displayByFirst());
			}
		}
	}
	
	
	/** 
	 * Displays an existing friend.
	 * pre: none
	 * post: An information for an existing friend has been displayed.
	 */
	public void findFriend(String fName, String lName) {
		int friendIndex;
		Friend friendToMatch, foundFriend;
		
	 	friendToMatch = new Friend(fName, lName);
	 	friendIndex = friends.indexOf(friendToMatch);			//retrieve location of account
	 	if (friendIndex > -1) {
	 		foundFriend = (Friend)friends.get(friendIndex);		//remove account
	 		System.out.println(foundFriend);
	 	} else {
	 		System.out.println("Friend record does not exist.");
	 	}
	}
	
	
	/**
	 * Friend records are written to a file for storage.
	 * pre: none
	 * post: friend records have been written to acctFile.
	 */
	public void update() {
		File friendsFile = new File("MyFriends.dat");
		
		try {
			FileOutputStream out = new FileOutputStream(friendsFile);
			ObjectOutputStream writeFriends = new ObjectOutputStream(out);
			writeFriends.writeInt(numFriends);
			for (Object frnd : friends){
				writeFriends.writeObject(frnd);
			}
			writeFriends.close();
		} catch (FileNotFoundException e) {
			System.out.println("File could not be found.");
    		System.err.println("FileNotFoundException: " + e.getMessage());
    	} catch (IOException e) {
			System.out.println("Problem with input/output.");
    		System.err.println("IOException: " + e.getMessage());
    	} 
	}
}