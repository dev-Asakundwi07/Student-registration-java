public class Student{
	//Data members: Private, so outside code can't touch them directly
	private String studentNumber;
    private String name;
    private int age;	
	private String course;
	
	//Constructor: sets the starting values
	public Student(String studentNumber, String name, int age, String course){
		this.studentNumber = studentNumber;
		setName(name);
		setAge(age);
		registerCourse(course);
	}
	
	//The getter methods
	public String getStudentNumber(){
		return studentNumber;
	}
	
	public String getName(){
		return name;
	}
	
	public int getAge(){
		return age;
	}
	
	public String getCourse(){
		return course;
	}
	
	//Setter methods
	public void setName(String name){
		if(name != null && !name.trim().isEmpty()){
			this.name = name.trim();
		}else{
			System.out.println("Invalid name. Name cannot be empty.");
		}
	}
	
	public void setAge(int age){
		if(age >= 16 && age <= 68){
			this.age = age;
		}else{
			System.out.println("Invalid age. Must be between 16 and 68.");
		}
	}
	
	//Course
	public void registerCourse(String course) {
        if(course != null && !course.trim().isEmpty()){
            this.course = course.trim();
            System.out.println(this.name + " registered for " + this.course);
        }else{
            System.out.println("Invalid course. Course cannot be empty.");
        }
    }
	
	//Print all of the student's details
	public void displayDetails(){
		System.out.println("---- Student Details -----");
		System.out.println("Student Number: " + studentNumber);
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Course: " + course);
		System.out.println("---------------------------------");
	}
}	