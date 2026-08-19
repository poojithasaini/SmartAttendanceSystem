import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AttendanceSystem system =
                new AttendanceSystem();

        Student s1 =
                new Student(
                    101,
                    "Poojitha",
                    "CSE-AIML",
                    3
                );

        Student s2 =
                new Student(
                    102,
                    "Aarohi",
                    "CSE-AIML",
                    3
                );

        Employee e1 =
                new Employee(
                    201,
                    "Rahul",
                    "CSE",
                    "Lecturer"
                );

        system.addPerson(s1);
        system.addPerson(s2);
        system.addPerson(e1);

        int choice = 0;

        do {

            System.out.println(
                "\n===================================="
            );

            System.out.println(
                "       SMART ATTENDANCE SYSTEM"
            );

            System.out.println(
                "===================================="
            );

            System.out.println(
                "1. Display All People"
            );

            System.out.println(
                "2. Mark Attendance"
            );

            System.out.println(
                "3. View Attendance"
            );

            System.out.println(
                "4. Generate Complete Report"
            );

            System.out.println(
                "5. Generate Person Report"
            );

            System.out.println(
                "6. Add Student"
            );

            System.out.println(
                "7. Add Employee"
            );

            System.out.println(
                "8. Exit"
            );

            System.out.print(
                "\nEnter your choice: "
            );

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        system.displayAllPeople();

                        break;

                    case 2:

                        System.out.print(
                            "Enter Person ID: "
                        );

                        int id = sc.nextInt();

                        System.out.print(
                            "Enter attendance (P/A): "
                        );

                        char status =
                            sc.next()
                              .toUpperCase()
                              .charAt(0);

                        if (status == 'P') {

                            system.markAttendance(
                                id,
                                true
                            );

                        } else if (status == 'A') {

                            system.markAttendance(
                                id,
                                false
                            );

                        } else {

                            System.out.println(
                                "Invalid status."
                            );
                        }

                        break;

                    case 3:

                        System.out.print(
                            "Enter Person ID: "
                        );

                        id = sc.nextInt();

                        system.displayAttendance(id);

                        break;

                    case 4:

                        system.generateReport();

                        break;

                    case 5:

                        System.out.print(
                            "Enter Person ID: "
                        );

                        id = sc.nextInt();

                        system.generatePersonReport(id);

                        break;

                    case 6:

                        System.out.print(
                            "Enter Student ID: "
                        );

                        int studentId =
                            sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                            "Enter Student Name: "
                        );

                        String studentName =
                            sc.nextLine();

                        System.out.print(
                            "Enter Branch: "
                        );

                        String branch =
                            sc.nextLine();

                        System.out.print(
                            "Enter Year: "
                        );

                        int year =
                            sc.nextInt();

                        Student student =
                            new Student(
                                studentId,
                                studentName,
                                branch,
                                year
                            );

                        system.addPerson(student);

                        break;

                    case 7:

                        System.out.print(
                            "Enter Employee ID: "
                        );

                        int employeeId =
                            sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                            "Enter Employee Name: "
                        );

                        String employeeName =
                            sc.nextLine();

                        System.out.print(
                            "Enter Department: "
                        );

                        String department =
                            sc.nextLine();

                        System.out.print(
                            "Enter Designation: "
                        );

                        String designation =
                            sc.nextLine();

                        Employee employee =
                            new Employee(
                                employeeId,
                                employeeName,
                                department,
                                designation
                            );

                        system.addPerson(employee);

                        break;

                    case 8:

                        System.out.println(
                            "\nThank you!"
                        );

                        break;

                    default:

                        System.out.println(
                            "Invalid choice."
                        );
                }

            } catch (Exception ex) {

                System.out.println(
                    "Invalid input!"
                );

                sc.nextLine();

            }

        } while (choice != 8);

        sc.close();
    }
}