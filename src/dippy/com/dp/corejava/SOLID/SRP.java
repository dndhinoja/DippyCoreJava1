package dippy.com.dp.corejava.SOLID;

import java.util.Date;

public class SRP {
    public static void main(String[] args) {

    }
}

class Movie{
//    public void printMovieDetails(){}
//    public void bookTicket(){}
//    public void SeatAssigning(){}

    String movieName;
    double ticketPrice;
    Date releaseDate;

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieName='" + movieName + '\'' +
                ", ticketPrice=" + ticketPrice +
                ", releaseDate=" + releaseDate +
                '}';
    }
}

class TicketBooking{
    public void ticketBooking(Movie movie){
        System.out.println("Logic for ticket booking");
    }
}
