package dippy.com.dp.corejava.SOLID;

import java.util.Date;

public class OpenClosePrinciple {
    public static void main(String[] args) {
        //rather than If-Else statement jema aapde extra object add karva modify karvu pade,
        // Try to use class-object structure
        Movie1 movie1 = new TVShow();
        movie1.calculatePrice();
    }
}

//class TicketBookingForMovie{
//    public void ticketBooking(Movie movie){
//        System.out.println("Logic for ticket booking");
//        if(movie instanceof TVShow){
//            System.out.println("book for 1 hour");
//        }
//        if(movie instanceof AnimatedMovie){
//            System.out.println("book free for kids");
//        }
//    }
//}
//
//class TVShow extends Movie{
//
//}
//class AnimatedMovie extends Movie{
//
//}

class Movie1{
    String movieName;
    double ticketPrice;
    Date releaseDate;

    public void calculatePrice(){

    }
}
class TVShow extends Movie1{
    @Override
    public void calculatePrice(){
        System.out.println("TVSHow");
    }
}
class AnimatedMovie extends Movie1{
    @Override
    public void calculatePrice(){
        System.out.println("AnimatedMovie");
    }
}
