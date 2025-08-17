package Request_Using_Rest_Assured;

public class POJOClassForPOST {
	
	int age;
	String name;
	String job;
	
	public POJOClassForPOST(int age, String name, String job){
		this.age = age;
		this.name = name;
		this.job = job;
		
	}
	
	public int getAge(){
		return age;
	}
	
	public void setAge(int age){
		this.age = age;
	}
	
	public String getName(){
		return name;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getJob(){
		return job;
	}
	
	public void setJob(String job){
		this.job = job;
	}

}
