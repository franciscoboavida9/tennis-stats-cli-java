package francisco.tenniscli.model;

public class Player {
    private final int id;
    private final int rank;
    private final String name;
    private final String country;

    public Player(int id, int rank, String name, String country) {
        this.id = id;
        this.rank = rank;
        this.name = name;
        this.country = country;
    }

    public int getId() {return id;}
    public int getRank() {return rank;}
    public String getName() {return name;}
    public String getCountry() {return country;}

    @Override
    public String toString() {
        return rank + ". " + name + " (" + country + ")";
    }
}
