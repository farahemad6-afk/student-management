import java.util.ArrayList;
import java.util.Scanner;

//Student class to hold student details
class student{
    private String name;
    private int age;
    private int id;

    //Constructor
    public student(String name, int age, int id){
        this.name = name;
        this.age = age;
        this.id = id;
    }

    //Getter
    public int getId(){
        return id;
    }

    //Display student info
    public void displayInfo(){
        System.out.println("ID:" +id+"| Name:" +name+ "| Age:" +age);
    }
}

//Main application class
public class Main{
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner= new Scanner(System.in);

 //Add student 
private static void addStudent()
    system.out.print("Enter student name:");
    String name = scanner.nextLine();

    System.out.print("Enter student age:");
    int age = scanner.nextInt();

    System.out.print("Enter student ID:");
    int id = scanner.nextInt();
    scanner.nextInt(); //clear buffer

    students.add(new Student(name, age, id));
    System.out.println("Student added successfully!");
}

//View all students
public static void viewStudents(){
    if(students.isEmpty()){
        System.out.println("No students found.");
    } else {
        System.out.println("\n--- Student List---");
        for(Student s : students){
            s.displayInfo();
        }
    }
}

//Search student by ID
public static void SearchStudent(){
    System.out.print("Enter student ID to search:");
    int id = scanner.nextInt();
    scanner.nextLine();  //clear buffer

    boolean found = false;
    for (Student s :students){
        if(s.getId() ==id){
            s.displayInfo();
            found = true;
            break;
        }
    }
    if(!found){
        System.out.println("Student not found.");
    }
}

//Main menu
public static void main(String[] args){
     while(true){ 
       System.out.println("\n---Student Management System---");
       System.out.println("1) Add Student");
       System.out.println("2)view All Student");
       System.out.println("3) Search Student");
       System.out.println("4) Exit");
       System.out.println("Choose an option:");

       int choice;
       try{
        choice = Integer.parseInt(scanner.nextLine()); //safer input
       } catch(NumberFormatException e){
        System.out.println("Invalid input. Please enter a number.");
        continue;
       }

       switch (choice){
        case 1-> addStudent();
        case 2-> viewStudents();
        case 3-> SearchStudent();
        case 4->{
            System.out.println("Exiting program...");
            return;
        }
        default -> System.out.println("Invalid option. Try again.")
      }

    }
   

}


         

    
   
  






