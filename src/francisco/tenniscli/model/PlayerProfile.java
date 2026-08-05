package francisco.tenniscli.model;

public class PlayerProfile {
    private final String turnedPro;
    private final String plays;
    private final String height;
    private final String weight;
    private final String residence;
    private final String coach;

    public PlayerProfile (String turnedPro, String plays, String height, String weight,
                          String residence, String coach) {
        this.turnedPro = turnedPro;
        this.plays = plays;
        this.height = height;
        this.weight = weight;
        this.residence = residence;
        this.coach = coach;
    }

    public String getTurnedPro() {return turnedPro;}
    public String getPlays() {return plays;}
    public String getHeight() {return height;}
    public String getWeight() {return weight;}
    public String getResidence() {return residence;}
    public String getCoach() {return coach;}

    @Override
    public String toString() {
        return "Profile [Pro: " + turnedPro + ", Plays: " + plays + ", Height: " + height +
                ", Weight: " + weight + ", Residence: " + residence + ", Coach: " + coach + "]";
    }
}
