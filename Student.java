public class Student extends Person {

    private String branch;
    private int year;

    public Student(int id, String name, String branch, int year) {
        super(id, name);
        this.branch = branch;
        this.year = year;
    }

    public Student(Student s) {
        super(s);
        this.branch = s.branch;
        this.year = s.year;
    }

    public String getBranch() {
        return branch;
    }

    public int getYear() {
        return year;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Student Details ---");

        System.out.println("ID     : " + getId());
        System.out.println("Name   : " + getName());
        System.out.println("Branch : " + branch);
        System.out.println("Year   : " + year);
    }
}