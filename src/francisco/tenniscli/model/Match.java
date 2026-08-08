package francisco.tenniscli.model;

public class Match {
    private final int winnerId;
    private final String date;
    private final String result;
    private String player1;
    private String player2;


    public Match (int winnerId, String date, String result, String player1, String player2) {
        this.winnerId = winnerId;
        this.date = date;
        this.result = result;
    }

    public int getWinnerId() {return winnerId;}
    public String getDate() {return date;}
    public String getResult() {return result;}
    public String getPlayer1() {return player1;}
    public String getPlayer2() {return player2;}

    @Override
    public String toString() {
        return "Match [Date: " + date + ", Winner ID: " + winnerId + ", Result: " + result + "]";
    }
}
