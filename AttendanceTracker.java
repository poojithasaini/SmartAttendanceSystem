public interface AttendanceTracker {

    void markAttendance(int id, boolean present);

    double calculateAttendance(int id);

    void displayAttendance(int id);
}