package profile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ProjectPage {
	Scanner scan=new Scanner(System.in);
	ArrayList<String> projects=new ArrayList<String>();
//	String url;
	private void addProjects(String projectURL) {
		
		projects.add(projectURL);
	
		
	}
	private void getProject(int index) throws IOException {
//		return projects.get(index);
		displayProject(index);
		
	}
	private void displayProject(int index) throws IOException {
		String  url=projects.get(index);
		FileReader fr=new FileReader(url);
		BufferedReader br=new BufferedReader(fr);
		String nextLine=br.readLine();
		while(nextLine!=null) {
			System.out.println(nextLine);
			nextLine= br.readLine();
		}
		br.close();
		

		
		
	}
	private ArrayList<String> getProjects() {
		return projects;

	}
	private String searchProject(String projectName) {
		if( projects.indexOf(projectName)>=0) {
		return "Project found ";	
		}
		else {
			return "project not found";
		}
		
	}
	
	public void projectInitialization() throws IOException {
	boolean projectloop = true;
	while (projectloop) {
		System.out.println(
				"Enter  \n1)addProjects \n2)get projects \n3)get project and display project \n4)search project \n5)to exit innerLoop");
		int choice3 = scan.nextInt();
		scan.nextLine();
		switch (choice3) {
		case 1:
			System.out.println("Enter the URL.. with out double quotes at begining and ending ");
			String Url = scan.nextLine();
			addProjects(Url);
			break;
		case 2:
			System.out.println(getProjects());
			break;

		case 3:
			System.out.println("Enter the project index ..");
			int projectIndex = scan.nextInt();
			getProject(projectIndex);
			break;

		case 4:
			System.out.println("Enter the project name :..");
			String projectName = scan.next();
			System.out.println(searchProject(projectName));
			break;

		case 5:
			projectloop = false;
			break;

		}

	}
	}
}
