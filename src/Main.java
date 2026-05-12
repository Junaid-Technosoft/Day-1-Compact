import classes.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        String choice = "";
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Junaid", "45-A", 22, "Working", "1234"));
        students.add(new Student(2, "Ali", "12-C", 21, "Sleeping", "1234"));
        students.add(new Student(3, "Hamza", "88-B", 22, "Eating","1234"));
        students.add(new Student(1, "Yaseen", "99-A", 22, "Working","1234"));


        displayUsersByStatus(students, "Working");

        while(true){
            choice = displayMenu(choice);
            if(choice.equals("0"))
                break;

            switch(choice){
                case "1":
                    displayUsersByStatus(students, "Working");
                    break;
                case "2":
                    displayUsersByStatus(students, "Sleeping");
                    break;
                case "3":
                    displayUsersByStatus(students, "Eating");
                    break;
                case "4":
                    loginFlow(students);
                    break;
                case "0":
                    choice = "0";
                    break;
                default:
                    System.out.println("Incorrect Choice");
            }


        }

    }

    public static void displayUsersByStatus(List<Student> students, String status){
        //Display Active Students (Practicing Decision Statements)
        for(Student std: students){
            if(std.getStatus() == status){
                System.out.println(std.getName());
            }
        }
    }

    public static String displayMenu(String choice){
        Scanner sc = new Scanner(System.in);

        //========== MENU ===========
        System.out.println("Press 1 to display Working Users");
        System.out.println("Press 2 to display Sleeping Users");
        System.out.println("Press 3 to display Eating Users");
        System.out.println("Press 4 to login");
        System.out.println("Press 0 to exit");
        System.out.println("====================================");

        return sc.nextLine();
    }

    public static void loginFlow(List<Student> students){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter username:");
        String username = sc.nextLine();
        System.out.println("Enter password:");
        String password = sc.nextLine();

        for(Student std: students){
            if(std.getName().equals(username) && std.getPassword().equals(password)){
                System.out.println("Logged in Student Id: "+std.getStudentId());
                System.out.println("Current Status: "+std.getStatus());
            }
        }



    }

}