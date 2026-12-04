package student_Grade_Manager;
public class Student  {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;
    private static int studentCount = 0;

    public Student(int id, String name) {
        this(id, name ,0.0 ,0.0);

    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.name = name;
        this.id = id;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade >=0 && mathGrade <=100){
            this.mathGrade = mathGrade;
        }
        else{
            System.out.println("invalid mathGrade and keeping old grade");
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if(scienceGrade >=0 && scienceGrade <=100){
            this.scienceGrade = scienceGrade;
        }
        else{
            System.out.println("invalid scienceGrade and keeping old grade");
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getMathGrade() {
        return mathGrade;
    }
    public double getAverage(){
        return (scienceGrade+mathGrade)/2.0;
    }
    public String getStatus(){
        if(getAverage()>=60.0){
            return "pass";
        }
        return "fail";
    }
    public void displayInfo(){
        System.out.println("name :  "+name+"  id :  "+id+"  scienceGrade :  "+scienceGrade+"  mathGrade :  "+mathGrade);
    }
}



