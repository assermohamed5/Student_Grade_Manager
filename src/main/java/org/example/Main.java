package org.example;

import java.util.Scanner;



public class Main {
    public static void sort(Student[] students  ){
        Student[] sortedStudents = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            sortedStudents[i] = students[i];
        }
        for (int i=0;i<sortedStudents.length;i++){
            for (int j = 0; j < sortedStudents.length - 1 - i; j++) {
                if(sortedStudents[j].getAverage()<sortedStudents[j+1].getAverage()){
                    Student temp = sortedStudents[j];
                    sortedStudents[j] = sortedStudents[j + 1];
                    sortedStudents[j + 1] = temp;
                }
            }

        }
        for (Student s : sortedStudents) {
            s.displayInfo();
            System.out.println("================");
        }
    }



    public static void menuOptions(int option, Student[] students, Scanner scanner){
        switch (option) {
            case 1 -> {
                System.out.println("The Number of Students is : " + Student.getStudentCount());
                for (Student s : students) {
                    s.displayInfo();
                    System.out.println("================");
                }
            }
            case 2 -> {
                System.out.print("Enter the ID you want to search for: ");
                int idSearch = scanner.nextInt();
                boolean found = false;

                for (int i = 0; i < students.length; i++) {
                    if (students[i].getId() == idSearch) {
                        students[i].displayInfo();
                        found = true;
                        break;
                    }
                }


                if (!found) {
                    System.out.println("Student not found.");
                }
            }

            case 3 -> {
                boolean found = false;
                double setMath;
                double setScience;
                System.out.print("Enter The Student Id You Wish to Update Their Grades: ");
                int idSearch = scanner.nextInt();
                for (int i = 0; i < students.length; i++) {
                    if (students[i].getId() == idSearch) {
                        found=true;
                        do {
                            System.out.println("Please enter the Math grade");
                            setMath = scanner.nextDouble();
                            System.out.println("Please enter the Science grade");
                            setScience = scanner.nextDouble();
                            if(setScience < 0 || setScience > 100 || setMath < 0 || setMath > 100){
                                System.out.println("Grades doesnt match please Re-Enter your grades");
                            }

                        } while (setScience < 0 || setScience > 100 || setMath < 0 || setMath > 100);

                        students[i].setScienceGrade(setScience);
                        students[i].setMathGrade(setMath);
                        break;
                    }

                }
                if (!found) {
                    System.out.println("ID not found.");
                }


            }
            case 4 -> {
                double maxAverage = students[0].getAverage();
                Student highestStudent=students[0];
                for(int i=0;i<students.length;i++) {
                    if (students[i].getAverage()>maxAverage){
                        maxAverage=students[i].getAverage();
                        highestStudent=students[i];
                    }
                }
                highestStudent.displayInfo();


            }
            case 5 -> {
                boolean passedStudents=false;
                for (Student s :students){
                    if (s.getAverage()>=60){
                        passedStudents=true;
                        s.displayInfo();
                    }
                }
                if (passedStudents==false){
                    System.out.println("No Students Passed");
                }

            }
            case 6 -> {
                int passCounter=0;
                int failCounter=0;
                for (Student s :students){
                    if(s.getStatus().equals("Pass")){
                        passCounter++;
                    }else{
                        failCounter++;
                    }
                }
                System.out.println("There Are " + passCounter  + " Passed Students And  " + failCounter + " Failed Students");

            }
            case 7 ->{
                sort(students);

            }
            case 0 -> {
                System.out.println("Thanks for Choosing Us!");

            }
        }
    }
    public static void displayMenu() {
        System.out.println("====================");
        System.out.println("Main Menu");
        System.out.println("1 · Display all");
        System.out.println("2 · Search by ID");
        System.out.println("3 · Update grades");
        System.out.println("4 · Highest average");
        System.out.println("5 · Display passed students");
        System.out.println("6 · Pass/fail totals");
        System.out.println("0 · Exit");
        System.out.println("====================");
        System.out.println("Choose an option: ");

    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberOfStudents;

        do {
            System.out.println("Please Enter The Number Of Students");
            numberOfStudents = scanner.nextInt();
            if(numberOfStudents<=0){
                System.out.println("Please Try Again With A Higher Number");
            }
        }while(numberOfStudents<=0);

        Student[] students=new Student[numberOfStudents];

        for (int i = 0; i < students.length; i++) {
            int id;
            boolean usedId;
            do{
                System.out.println("Enter id of student "+(i+1)+":");
                id=scanner.nextInt();
                usedId=false;

                for (int j = 0; j < i; j++) {
                    if(students[j].getId()==id){
                    usedId=true;
                    System.out.println("Id is already taken try again");
                    break;
                    }
                }

            }while(usedId);
            scanner.nextLine();
            System.out.println("Enter Name : ");
            String name=scanner.nextLine();


            double mathGrade;
            do{
                System.out.println("Enter Student"+(i+1)+" Math grade: ");
                mathGrade=scanner.nextDouble();
                if(mathGrade<0 || mathGrade>100){
                    System.out.println("Invalid Grade , try again ");
                }
            }while(mathGrade < 0 || mathGrade > 100);



            double scienceGrade;
            do{
                System.out.println("Enter Student"+(i+1)+" Science grade: ");
                scienceGrade=scanner.nextDouble();
                if(scienceGrade<0 || scienceGrade>100){
                    System.out.println("Invalid Grade , try again ");
                }
            }while(scienceGrade < 0 || scienceGrade > 100);

            students[i] = new Student(id, name, mathGrade, scienceGrade);

        }

        int option;
        do {
          displayMenu();
            option = scanner.nextInt();

            menuOptions(option,students,scanner);

        }while(option!=0);




    }
}













