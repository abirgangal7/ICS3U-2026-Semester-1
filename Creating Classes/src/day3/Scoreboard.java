package day3;

public class Scoreboard {

    private String team1;
    private String team2;
    private int score1;
    private int score2;
    private boolean team1Active; 

    public Scoreboard(String t1, String t2){
        team1 = t1;
        team2 = t2;
        score1 = 0;
        score2 = 0;
        team1Active = true;
    }
    public void recordPlay(int score){
        if (team1Active){
            score1 += score;
        } else {
            score2 += score;
        }
        if (score ==  0);
        team1Active = !team1Active;
    }
    
} 
