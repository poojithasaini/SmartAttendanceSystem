import java.util.ArrayList;
import java.util.List;

public class AttendanceSystem
        implements AttendanceTracker, ReportGenerator {

    private List<Person> people;
    private List<AttendanceRecord> records;

    public AttendanceSystem() {

        people = new ArrayList<>();
        records = new ArrayList<>();
    }

    public void addPerson(Person person) {

        people.add(person);

        records.add(
            new AttendanceRecord(person.getId())
        );

        System.out.println(
            person.getName() +
            " added successfully."
        );
    }

    private Person findPerson(int id) {

        for (Person p : people) {

            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    private AttendanceRecord findRecord(int id) {

        for (AttendanceRecord record : records) {

            if (record.getPersonId() == id) {
                return record;
            }
        }

        return null;
    }

    @Override
    public void markAttendance(
            int id,
            boolean present) {

        Person person = findPerson(id);

        if (person == null) {

            System.out.println(
                "Person not found."
            );

            return;
        }

        AttendanceRecord record =
                findRecord(id);

        if (record != null) {

            record.markAttendance(present);

            if (present) {

                System.out.println(
                    person.getName() +
                    " marked PRESENT."
                );

            } else {

                System.out.println(
                    person.getName() +
                    " marked ABSENT."
                );
            }
        }
    }

    @Override
    public double calculateAttendance(int id) {

        AttendanceRecord record =
                findRecord(id);

        if (record == null) {
            return 0;
        }

        return record.getPercentage();
    }

    @Override
    public void displayAttendance(int id) {

        Person person = findPerson(id);

        AttendanceRecord record =
                findRecord(id);

        if (person == null || record == null) {

            System.out.println(
                "Person not found."
            );

            return;
        }

        System.out.println(
            "\n--- Attendance Details ---"
        );

        System.out.println(
            "ID   : " + person.getId()
        );

        System.out.println(
            "Name : " + person.getName()
        );

        System.out.println(
            "Total Days   : " +
            record.getTotalDays()
        );

        System.out.println(
            "Present Days : " +
            record.getPresentDays()
        );

        System.out.printf(
            "Attendance   : %.2f%%\n",
            record.getPercentage()
        );
    }

    @Override
    public void generateReport() {

        System.out.println(
            "\n================================"
        );

        System.out.println(
            "      SMART ATTENDANCE REPORT"
        );

        System.out.println(
            "================================"
        );

        for (Person person : people) {

            AttendanceRecord record =
                    findRecord(person.getId());

            System.out.println(
                "\nID: " + person.getId()
            );

            System.out.println(
                "Name: " + person.getName()
            );

            System.out.println(
                "Type: " +
                person.getClass().getSimpleName()
            );

            System.out.printf(
                "Attendance: %.2f%%\n",
                record.getPercentage()
            );
        }
    }

    @Override
    public void generatePersonReport(int id) {

        Person person = findPerson(id);

        AttendanceRecord record =
                findRecord(id);

        if (person == null || record == null) {

            System.out.println(
                "Person not found."
            );

            return;
        }

        System.out.println(
            "\n================================"
        );

        System.out.println(
            "        PERSON REPORT"
        );

        System.out.println(
            "================================"
        );

        person.displayDetails();

        System.out.printf(
            "\nAttendance Percentage: %.2f%%\n",
            record.getPercentage()
        );
    }

    public void displayAllPeople() {

        System.out.println(
            "\n--- All People ---"
        );

        for (Person person : people) {

            person.displayDetails();

            System.out.println(
                "--------------------------------"
            );
        }
    }
}