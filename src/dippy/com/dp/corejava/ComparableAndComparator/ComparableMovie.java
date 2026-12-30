package dippy.com.dp.corejava.ComparableAndComparator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ComparableMovie implements Comparable<ComparableMovie>{

    private Date releaseDate;
    private String movieName;
    private int rating;

    public ComparableMovie(Date releaseDate, String movieName, int rating) {
        this.releaseDate = releaseDate;
        this.movieName = movieName;
        this.rating = rating;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ComparableMovie that = (ComparableMovie) o;

        if (rating != that.rating) return false;
        if (!releaseDate.equals(that.releaseDate)) return false;
        return movieName.equals(that.movieName);
    }

    @Override
    public int hashCode() {
        int result = releaseDate.hashCode();
        result = 31 * result + movieName.hashCode();
        result = 31 * result + rating;
        return result;
    }

    @Override
    public int compareTo(ComparableMovie o) {
        return Integer.compare(this.rating, o.rating);
        //return this.movieName.compareTo(o.movieName);
        //return this.releaseDate.compareTo(o.releaseDate);
        //return this.rating - o.rating;
//        if(this.rating==o.rating)
//            return 0;
//        else if(this.rating > o.rating)
//            return 1;
//        else
//            return -1;
    }

    @Override
    public String toString() {
        return "ComparableMovie{" +
                "releaseDate=" + releaseDate +
                ", movieName='" + movieName + '\'' +
                ", rating=" + rating +
                '}';
    }
}


class SortingComparingObject{
    public static void main(String[] args) throws ParseException {

        List<ComparableMovie> list = new ArrayList<>();
        list.add(new ComparableMovie(new SimpleDateFormat("dd-MM-yyyy").parse("02-12-2024"), "DDLJ", 5));
        list.add(new ComparableMovie(new SimpleDateFormat("dd-MM-yyyy").parse("02-11-2024"), "Deadpool", 6));
        list.add(new ComparableMovie(new SimpleDateFormat("dd-MM-yyyy").parse("23-12-2024"), "DDLJ", 5));

        //Collections.sort(list);
//        ComparingClass comparingClass = new ComparingClass();
//        Collections.sort(list, comparingClass);
//        for (ComparableMovie c: list)
//            System.out.println(c);

        Comparator<ComparableMovie> comparator = Comparator.comparing((ComparableMovie movie) -> movie.getMovieName())
                .thenComparing((ComparableMovie mo) -> mo.getRating())
                .thenComparing((ComparableMovie m) -> m.getReleaseDate(), Comparator.reverseOrder());
        Comparator<ComparableMovie> comparator1 = Comparator.comparing((ComparableMovie movie) -> movie.getMovieName());



        Collections.sort(list, comparator);
        for (ComparableMovie c: list)
           System.out.println(c);
    }
}

class ComparingClass implements Comparator<ComparableMovie>{
    @Override
    public int compare(ComparableMovie o1, ComparableMovie o2) {
        return Integer.compare(o1.getRating(), o2.getRating());
//        int comValue = o1.getRating()-o2.getRating();
//        if(comValue==0){
//            return o1.getMovieName().compareTo(o2.getMovieName());
//        }
//        return comValue;
    }
}
