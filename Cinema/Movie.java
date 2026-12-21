package Cinema;
public class Movie {
    private String title;
    private int durationMinutes;
    private double rating;
    private boolean ageRestricted;
    public Movie() {
        this.title = "Untitled";
        this.durationMinutes = 90;
        this.rating = 5.0;
        this.ageRestricted = false;
    }
    public Movie(String title, int durationMinutes, double rating, boolean ageRestricted) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
        setRating(rating);
        this.ageRestricted = ageRestricted;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        } else {
            this.title = "Untitled";
        }
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        } else {
            this.durationMinutes = 90;
        }
    }
    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        if (rating >= 0.0 && rating <= 10.0) {
            this.rating = rating;
        } else {
            this.rating = 0.0;
        }
    }
    public boolean isAgeRestricted() {
        return ageRestricted;
    }
    public void setAgeRestricted(boolean ageRestricted) {
        this.ageRestricted = ageRestricted;
    }
    public boolean isLongMovie() {
        return durationMinutes >= 120;
    }
    public void applyRatingBoost(double delta) {
        double updated = this.rating + delta;
        if (updated > 10.0) {
            this.rating = 10.0;
        } else if (updated < 0.0) {
            this.rating = 0.0;
        } else {
            this.rating = updated;
        }
    }
    public String getInfo() {
        return "Movie{title='" + title + "', durationMinutes=" + durationMinutes
                + ", rating=" + rating + ", ageRestricted=" + ageRestricted + "}";
    }
}
