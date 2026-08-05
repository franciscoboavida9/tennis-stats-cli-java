package francisco.tenniscli.model;

public class Match {
    private final int winnerId;
    private final String date;
    private final String result;

    public Match (int winnerId, String date, String result) {
        this.winnerId = winnerId;
        this.date = date;
        this.result = result;
    }

    public int getWinnerId() {return winnerId;}
    public String getDate() {return date;}
    public String getResult() {return result;}

    @Override
    public String toString() {
        return "Match [Date: " + getDate() + ", Winner ID: " + winnerId + ", Result: " + result + "]";
    }
}
