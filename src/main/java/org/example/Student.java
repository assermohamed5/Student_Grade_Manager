package org.example;



public class Student {
    private final int id;

    private static int studentCount=0;


    private String name;
    private double mathGrade;
    private double scienceGrade;


    public Student(int id, String name){
       this(id,name,0.0,0.0);
    }
    public Student(int id, String name, double mathGrade, double scienceGrade){
        this.id=id;
        this.name=name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);

        studentCount++;
    }



    public void setScienceGrade(double scienceGrade) {
        if(scienceGrade>=0 && scienceGrade<=100){
        this.scienceGrade = scienceGrade;}

        else {
            System.out.println("Invalid Value");
        }
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade>=0 && mathGrade<=100){
            this.mathGrade = mathGrade;}

        else {
            System.out.println("Invalid Value");
        }
    }

    public int getId() {
        return id;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public String getName() {
        return name;
    }

    public static int getStudentCount() {
        return studentCount;
    }

 public void displayInfo(){
     System.out.println("ID: "+id);
     System.out.println("Name: "+name);
     System.out.println("Math Grade: "+mathGrade);
     System.out.println("Science Grade: "+scienceGrade);
     System.out.println("Average: "+getAverage());
     System.out.println("Status: "+getStatus());
     System.out.println("Student Count: "+getStudentCount());
 }

    public String getStatus(){

        if(getAverage()>=60){
            return "Pass";
        }
        else{
            return "Fail";
        }
    }
 public double getAverage(){

        return (mathGrade+scienceGrade)/2;
 }



}
