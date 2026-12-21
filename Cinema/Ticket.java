package Cinema;
public class Ticket {
    private String movieTitle;
    private int seatNumber;
    private double price;
    private boolean isPaid;
    public Ticket() {
        this.movieTitle = "Untitled";
        this.seatNumber = 1;
        this.price = 1500.0;
        this.isPaid = false;
    }
    public Ticket(String movieTitle, int seatNumber, double price, boolean isPaid) {
        setMovieTitle(movieTitle);
        setSeatNumber(seatNumber);
        setPrice(price);
        this.isPaid = isPaid;
    }
    public String getMovieTitle() {
        return movieTitle;
    }
    public void setMovieTitle(String movieTitle) {
        if (movieTitle != null && !movieTitle.isBlank()) {
            this.movieTitle = movieTitle;
        } else {
            this.movieTitle = "Untitled";
        }
    }
    public int getSeatNumber() {
        return seatNumber;
    }
    public void setSeatNumber(int seatNumber) {
        if (seatNumber > 0) {
            this.seatNumber = seatNumber;
        } else {
            this.seatNumber = 1;
        }
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price >= 0.0) {
            this.price = price;
        } else {
            this.price = 0.0;
        }
    }
    public boolean isPaid() {
        return isPaid;
    }
    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }
    public double calculateDiscountedPrice(double discountPercent) {
        if (discountPercent <= 0.0) {
            return price;
        }
        if (discountPercent >= 100.0) {
            return 0.0;
        }
        return price * (1.0 - discountPercent / 100.0);
    }
    public void markAsPaid() {
        this.isPaid = true;
    }
    public String getInfo() {
        return "Ticket{movieTitle='" + movieTitle + "', seatNumber=" + seatNumber
                + ", price=" + price + ", isPaid=" + isPaid + "}";
    }
}