public class Scoreboard {
    private String team1Name;
    private String team2Name;
    private int team1Score;
    private int team2Score;
    private boolean team1Active;

    public Scoreboard(String team1Name,String team2Name){
        team1Score = 0;
        team2Score = 0;
        team1Active = true;
        this.team1Name = team1Name;
        this.team2Name = team2Name;
    }
    public void recordPlay(int points){
        if(points != 0){
            if(team1Active)
                team1Score += points;
            else team2Score += points;
        }
        else
            team1Active = ! team1Active;
    }
    public String getScore(){
        String currentTeam = team1Name;
        if(!team1Active)
            currentTeam = team2Name;
        return  team1Score + "-" + team2Score + "-" + currentTeam;
    }
}
