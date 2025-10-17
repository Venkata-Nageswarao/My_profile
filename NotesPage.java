package profile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class NotesPage {
	
	Scanner scan=new Scanner(System.in);
	ArrayList<String> notes=new ArrayList<String>();
	private void addNotes(String note) {
		notes.add(note);
		
	}
	private ArrayList<String> getNotes() {
		return notes;
	}
	private void getNote(int index) throws IOException {
//		return projects.get(index);
		displayNote(index);
		
	}
	private void displayNote(int index) throws IOException {
		String  url=notes.get(index);
		FileReader fr=new FileReader(url);
		BufferedReader br=new BufferedReader(fr);
		String nextLine=br.readLine();
		while(nextLine!=null) {
			System.out.println(nextLine);
			nextLine= br.readLine();
		}
		br.close();
		

		
		
	}
	
	private String searchNote(String noteName) {
		if( notes.indexOf(noteName)>=0) {
		return "Note found ";	
		}
		else {
			return "Note not found";
		}
		
	}
	public  void notesObjectInitialization() throws IOException ,Initialization_Exception{
		boolean noteloop = true;
		while (noteloop) {
			System.out.println(
					"Enter  \n1)addNotes \n2)get Notes \n3)get note and display note \n4)search note \n5)to exit innerLoop");
			int choice3 = scan.nextInt();
			scan.nextLine();
			if(choice3>=1 && choice3<=5) {
			switch (choice3) {
			case 1:
				System.out.println("Enter the URL.. with out double quotes at begining and ending ");
				String Url = scan.nextLine();
				
				addNotes(Url);
				
				
				break;
			case 2:
				System.out.println(getNotes());
				break;

			case 3:
				System.out.println("Enter the project index ..");
				int noteIndex = scan.nextInt();
				getNote(noteIndex);
				break;

			case 4:
				System.out.println("Enter the project name :..");
				String noteName = scan.next();
				System.out.println(searchNote(noteName));
				break;

			case 5:
				noteloop = false;
				break;

			}
		}
			else {
				throw new Initialization_Exception("selected  option is not present \n please select available option..");
			}

		}
	}
}
