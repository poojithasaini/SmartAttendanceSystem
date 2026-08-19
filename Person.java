public abstract class Person {

    private int id;
    private String name;

    static String organization;

    static {
        organization = "SRITW College";
        System.out.println("Smart Attendance System Started...");
    }

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Person(Person p) {
        this.id = p.id;
        this.name = p.name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void displayDetails();

    class PersonInfo {

        public void showInfo() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Organization: " + organization);
        }
    }
}