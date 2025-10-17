package profile;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;
//E:\javanotes\Corejava\Classes&ObjectsConcepts & InnerClass\InnerclassTypedNotes\AnonymousInnerClass.txt

public class Main_UserInterface extends Student_Profile {

	static Scanner scan = new Scanner(System.in);
	static Student_Profile profile = null;

	public static void main(String[] args) throws Initialization_Exception, IOException {
		HashMap< String, Student_Profile> mapObject=new HashMap< String, Student_Profile>();

		boolean profileLoop = true;
		while (profileLoop) {
			System.out.println("Enter \n1) To create profile \n2)To login account \n3) get accounts \n4)To exit");
			int choice = scan.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter the details \nName : \nPhone number : \nGmail : ");
				String name = scan.next();
				Long phoneNo = scan.nextLong();
				String gmail = scan.next();
				profile = new Student_Profile(name, phoneNo, gmail);
				System.out.println(profile);
				mapObject.put(gmail, profile);
				myOptions(profile);
				break;
			case 2:
				System.out.println("Enter the gmail");
				String checkingMail=scan.next();
				if(mapObject.containsKey(checkingMail)) {
				
				Student_Profile sp= mapObject.get(checkingMail);	
				System.out.println("Name : "+sp.getName()+"Mail : "+sp.getGmail()+"PhoneNumber : "+sp.getPhoneNumber());
				myOptions(sp);

					}
				else {
					System.out.println("No such eail exists");
				}
				
				break;
			case 3:
				Iterator<String> iteration =mapObject.keySet().iterator();
				
				while(iteration.hasNext()) {
					String key=iteration.next();
					Student_Profile value=mapObject.get(key);
					System.out.println("Name : "+value.getName()+" mail : "+value.getGmail()+" phone number : "+value.getPhoneNumber());
				}
				break;
			case 4:
				profileLoop = false;
				break;
			}
			

		}

	}
	
	private static  void myOptions(Student_Profile profiles) throws IOException, Initialization_Exception {
		boolean interfaceLoop=true;
		while(interfaceLoop){
		System.out.println("enter your option \n1)Notes  \n2)Projects \n3)Videos \n4) to Exit");
		int choice2 = scan.nextInt();
		scan.nextLine();
		switch (choice2) {
		case 1:
			profiles.getNotes().notesObjectInitialization();
			break; 
		case 2:
			profiles.getProjects().projectInitialization();
			break;
		case 3:
			System.out.println("videos");
			break;
		case 4:
			interfaceLoop=false;
			break;
		}
	}
	}
	
	}

