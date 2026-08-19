public class AttendanceRecord {

    private int personId;
    private int totalDays;
    private int presentDays;

    public AttendanceRecord(int personId) {

        this.personId = personId;
        this.totalDays = 0;
        this.presentDays = 0;
    }

    public int getPersonId() {
        return personId;
    }

    public int getTotalDays() {
        return totalDays;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public void markAttendance(boolean present) {

        totalDays++;

        if (present) {
            presentDays++;
        }
    }

    public double getPercentage() {

        if (totalDays == 0) {
            return 0;
        }

        return (presentDays * 100.0) / totalDays;
    }
}