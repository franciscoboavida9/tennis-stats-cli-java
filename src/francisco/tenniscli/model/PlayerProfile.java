package francisco.tenniscli.model;

public class PlayerProfile {
    private final String name;
    private final String country;
    private final String turnedPro;
    private final String plays;
    private final String height;
    private final String weight;
    private final String residence;
    private final String coach;

    public PlayerProfile (String name, String country, String turnedPro, String plays,
                          String height, String weight, String residence, String coach) {
        this.name = name;
        this.country = country;
        this.turnedPro = turnedPro;
        this.plays = plays;
        this.height = height;
        this.weight = weight;
        this.residence = residence;
        this.coach = coach;
    }

    public String getName() {return name;}
    public String getCountry() {return country;}
    public String getTurnedPro() {return turnedPro;}
    public String getPlays() {return plays;}
    public String getHeight() {return height;}
    public String getWeight() {return weight;}
    public String getResidence() {return residence;}
    public String getCoach() {return coach;}

    @Override
    public String toString() {
        return "| Name: " + name + " | Country: " + country +  " | " +
                "\n| Turned Pro: " + turnedPro + " | Plays: " + plays +  " | " + "\n| Height: " + height +
                " | Weight: " + weight + " | " + "\n| Residence: " + residence + " | Coach: " + coach + " | ";
    }
}
