package profile;

public class Student_Profile {
	private String name;
	private long phoneNumber;
	private String gmail;
	private NotesPage notePage;
	private ProjectPage projectPage;
	private VideosPage videoPage;
	public Student_Profile() {
	}
	public Student_Profile(String name, long phoneNumber, String gmail) throws Initialization_Exception {
		if (Validation.phoneNumber_Validation(phoneNumber))
			this.phoneNumber = phoneNumber;
		else {
			throw new Initialization_Exception("Enter phone number with exact 10 digits");
		}
		this.name = name;
		if (Validation.gmail_Validation(gmail)) {
			this.gmail = gmail;
		} else {
			throw new Initialization_Exception(
					"mail last must be @gmail.com \n already in database  try with another name");
		}
		this.notePage = new NotesPage();
		this.videoPage = new VideosPage();
		this.projectPage = new ProjectPage();
	}
	public NotesPage getNotes() {
		return notePage;
	}
	public ProjectPage getProjects() {
		return projectPage;
	}
	public VideosPage getVideos() {
		return videoPage;
	}
	public String getName() {
		return name;
	}
	public long getPhoneNumber() {
		return phoneNumber;
	}
	public String getGmail() {
		return gmail;
	}
	public String toString() {
		return "[Name : " + name + " " + "phoneNumbr : " + phoneNumber + "mail : " + gmail + "]";
	}
}
