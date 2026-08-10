package francisco.tenniscli.model;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Match {
    private final String date;
    private final String winnerName;
    private final String result;

    public Match (String date, String winnerName, String result) {
        this.date = date;
        this.winnerName = winnerName;
        this.result = result;
    }

    public String getDate() {return date;}
    public String getWinnerName() {return winnerName;}
    public String getResult() {return result;}

    @Override
    public String toString() {
        String cleanDate = this.date;
        ZonedDateTime zdt = ZonedDateTime.parse(this.date);
        cleanDate = zdt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // Format as a padded ASCII row
        // %-10s = 10 chars left-aligned (Date)
        // %-15s = 15 chars left-aligned (Winner)
        // %-36s = 36 chars left-aligned (Result)
        return String.format("| %-10s | %-15s | %-36s |", cleanDate, winnerName, result);    }
}
