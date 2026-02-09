class Student {
    private String name;
    private int rollNumber;
    private char grade;

    public void setData(String name, int rollNumber, char grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    public void display() {
        System.out.println(name + " " + rollNumber + " " + grade);
    }
}

public class studentinfo{
    public static void main(String[] args) {
        Student s = new Student();
        s.setData("Amit", 101, 'A');
        s.display();
    }
}