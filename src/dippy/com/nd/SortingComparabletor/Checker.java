package dippy.com.nd.SortingComparabletor;

import java.util.Comparator;

public class Checker implements Comparator<Player> {
    public int compare(Player p1, Player p2) {
        // TODO Auto-generated method stub
//        if(p1.score > p2.score){
//            return -1;
//        }
//        else if(p1.score == p2.score){
//            return p1.name.compareTo(p2.name);
//        }
//        else
//            return 1;
        return Comparator.comparing(Player::getScore).reversed()
                .thenComparing(Player::getName)
                .compare(p1, p2);
    }
}
