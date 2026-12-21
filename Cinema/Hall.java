package Cinema;
public class Hall {
    private static int totalHallsCreated = 0;
    private String hallName;
    private int totalSeats;
    private int bookedSeats;
    private boolean is3D;
    public Hall() {
        this.hallName = "Hall 1";
        this.totalSeats = 50;
        this.bookedSeats = 0;
        this.is3D = false;
        totalHallsCreated++;
    }
    public Hall(String hallName, int totalSeats, int bookedSeats, boolean is3D) {
        setHallName(hallName);
        setTotalSeats(totalSeats);
        setBookedSeats(bookedSeats);
        this.is3D = is3D;
        totalHallsCreated++;
    }
    public static int getTotalHallsCreated() {
        return totalHallsCreated;
    }
    public String getHallName() {
        return hallName;
    }
    public void setHallName(String hallName) {
        if (hallName != null && !hallName.isBlank()) {
            this.hallName = hallName;
        } else {
            this.hallName = "Hall 1";
        }
    }
    public int getTotalSeats() {
        return totalSeats;
    }
    public void setTotalSeats(int totalSeats) {
        if (totalSeats > 0) {
            this.totalSeats = totalSeats;
        } else {
            this.totalSeats = 50;
        }
        if (this.bookedSeats > this.totalSeats) {
            this.bookedSeats = this.totalSeats;
        }
    }
    public int getBookedSeats() {
        return bookedSeats;
    }
    public void setBookedSeats(int bookedSeats) {
        if (bookedSeats >= 0 && bookedSeats <= this.totalSeats) {
            this.bookedSeats = bookedSeats;
        }
    }
    public boolean is3D() {
        return is3D;
    }
    public void set3D(boolean is3D) {
        this.is3D = is3D;
    }
    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }
    public boolean bookSeats(int count) {
        if (count <= 0 || count > getAvailableSeats()) {
            return false;
        }
        bookedSeats += count;
        return true;
    }
    public String getInfo() {
        return "Hall{hallName='" + hallName + "', totalSeats=" + totalSeats
                + ", bookedSeats=" + bookedSeats + ", is3D=" + is3D + "}";
    }
}