public class Employee extends Person {

    private String department;
    private String designation;

    public Employee(int id, String name,
                    String department,
                    String designation) {

        super(id, name);

        this.department = department;
        this.designation = designation;
    }

    public Employee(Employee e) {

        super(e);

        this.department = e.department;
        this.designation = e.designation;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- Employee Details ---");

        System.out.println("ID          : " + getId());
        System.out.println("Name        : " + getName());
        System.out.println("Department  : " + department);
        System.out.println("Designation : " + designation);
    }
}