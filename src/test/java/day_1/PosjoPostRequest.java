package day_1;

public class PosjoPostRequest {
	
	String name;
	String location;
	String phoneNumber;
	String course[];
	
	public String getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getLocation() {
		return location;
	}
	
	public void setLocation(String location) {
		this.location = location;
	}
	
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public String[] getCourse() {
		return course;
	}
	
	public void setCourses(String[] course) {
		this.course = course;
	}
	
	

}
