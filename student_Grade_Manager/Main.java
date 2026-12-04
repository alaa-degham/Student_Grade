package student_Grade_Manager;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
public class Main {
    public static void menu(){

        System.out.println("1- Display All students");
        System.out.println("2- search by id");
        System.out.println("3- update grades");
        System.out.println("4- highestAverage ");
        System.out.println("5- displayPassed");
        System.out.println("6- passFailTotals");
        System.out.println("7- sortByAverage");
        System.out.println("0- exit");

    }
    static Scanner scan = new Scanner(System.in);
    public  static void displayAll(Student[]students) {
        System.out.println("total students" + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }
    public static void searchById(Student[]students) {
        System.out.println("enter your id");
        int id = scan.nextInt();
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                students[i].displayInfo();
                return;
            }
        }

        System.out.println("student not found");


    }
    public static void updateGrade(Student[]students) {

        System.out.println("enter Id to update");
        int id = scan.nextInt();
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                System.out.println(" enter the new math grade");
                double mathGrade = scan.nextDouble();
                System.out.println(" enter the new science grade");
                double scienceGrade = scan.nextDouble();
                students[i].setMathGrade(mathGrade);
                students[i].setScienceGrade(scienceGrade);
                System.out.println("grades update successfully");
                return;
            }
        }
        System.out.println("student not found");


    }
    public static void highestAverage(Student[]students) {
        Student top = students[0];
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() > top.getAverage()) {
                top = students[i];
            }
        }

        System.out.println(" the highest average student is");
        top.displayInfo();

        for (int i = 0; i < students.length; i++) {
            if (students[i] != top && students[i].getAverage() == top.getAverage()) {
                System.out.println("equal highest grade");
                students[i].displayInfo();
            }
        }
    }
    public static void displayPassed(Student[]students){
        boolean anyPassed =false;
        for( int i=0 ; i< students.length ;i++){
            if(students[i].getAverage()>=60.0){
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if(!anyPassed){
            System.out.println("no student pass");
        }
    }
    public static void passFailTotals(Student[]students){
        int pass=0 ,fail=0;
        for(int i=0 ;i< students.length ;i++){
            if(students[i].getStatus().equals("pass")){
                pass++;
            }else{
                fail++;
            }
        }
        System.out.println("total passed students "+pass);
        System.out.println("total failed students "+fail);

    }
    public static void sortByAverage(Student[]students){
        Arrays.sort(students, Comparator.comparingDouble(Student::getAverage).reversed());
        System.out.println("student sorted by average descending");
        for(int i=0 ; i< students.length ;i++ ){
            students[i].displayInfo();
        }
    }
    public static void main(String[] args) {
        int n;

        do {
            System.out.println("enter positive num of students");
            n = scan.nextInt();
        } while (n <= 0);
        Student[] students = new Student[n];
        for(int i=0 ; i<n ;i++){
            System.out.println("student"+(i+1));
            int id;
            boolean dublicated;
            do{
                System.out.println("enter your unique id");
                dublicated=false;
                id=scan.nextInt();
                for(int j=0 ; j<i ;j++){
                    if(students[j].getId()== id){
                        dublicated=true;
                        System.out.println("Id already used try again");
                        break;
                    }
                }
            }while(dublicated);

            System.out.println("enter your name");
            String name=scan.next();

            double mathGrade;
            do{
                System.out.println("enter your mathGrade");
                mathGrade= scan.nextDouble();

            }while (mathGrade<0||mathGrade>100);

            double scienceGrade;
            do{
                System.out.println("enter your scienceGrade");
                scienceGrade= scan.nextDouble();
            }while (scienceGrade<0||scienceGrade>100);
            students[i]= new Student(id ,name ,mathGrade ,scienceGrade);
        }
        int choice;
        do{
           menu();
            System.out.println("enter your choice");
            choice=scan.nextInt();

            switch (choice){
                case 1:
                {
                    displayAll(students);
                    break;
                }
                case 2:
                {
                    searchById(students);
                    break;
                }
                case 3:
                {
                    updateGrade(students);
                    break;
                }
                case 4:
                {
                    highestAverage(students);
                    break;
                }
                case 5:
                {
                    displayPassed(students);
                    break;
                }
                case 6:
                {
                    passFailTotals(students);
                    break;
                }
                case 7:
                {
                    sortByAverage(students);
                    break;
                }
                case 0:
                {
                    System.out.println(" Exiting");
                    break;
                }
                default:

                    System.out.println("invalid choice ");

            }
        }while(choice  !=0);

    }
    }

