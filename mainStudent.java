
import java.util.ArrayList;
import java.util.Scanner;

public class mainStudent {
    public static void main(String[] args) {
            Scanner myObj = new Scanner(System.in);
            ArrayList<student> students = new ArrayList<>();


        students.add(new student("Christian", 21, 1));
        students.add(new student("Mark", 21, 2));
        students.add(new student("James", 20, 3));
        students.add(new student("Casper", 19, 4));

        for(int i = 0; i < students.size(); i++){
            student s = students.get(i);
            System.out.println(s.id + " - " + s.name + " - " + s.age);
        }
                int choice;
        do {

            System.out.println("\n=== MENU ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            System.out.println("Input number of choice: ");
            choice = myObj.nextInt();

            switch(choice){
                case 1:

                    break;
                case 2:
//                    student.displayInfo();
                    break;
                case 3:

                    break;
            }


        } while(choice < 1 || choice > 3);

        }
    }

