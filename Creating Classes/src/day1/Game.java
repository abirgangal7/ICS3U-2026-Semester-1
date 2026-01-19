package day1;

public class Game {
    public static void main(String[] args) {
        Die die1 = new Die(10);
        Die die2 = new Die(10);

        int score1 = 0;
        int score2 = 0;
        int ties = 0;

        for(i = 0; i < 10; i++){
            die1.roll();
            die2.roll();
            
            if (die1.getFace() > die2.getFace())
                score1++;
            else if (die1.getFace() < die2.getFace())
                score2++;
            else
                ties++;
            if (die1.compareTo(>0))
                score1++;
            else if (die1.compareTo(<0))
                score2++;
            else
                ties++;
        }
        System.out.println(score1);
        System.out.println(score2);
        System.out.println(ties);
        }
    }


