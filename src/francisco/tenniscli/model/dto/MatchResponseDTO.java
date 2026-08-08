package francisco.tenniscli.model.dto;

import com.google.gson.annotations.SerializedName;
import francisco.tenniscli.model.Match;

import java.util.List;

/**
 * Data Transfer Object (DTO) representing the root JSON response from the RapidAPI H2H matches endpoint.
 */
public class MatchResponseDTO {
    public List<MatchItemDTO> data;

    /**
     * Represents a single match
     */
    public static class MatchItemDTO {
        public String date;
        @SerializedName("match_winner")
        public int match_winner;

    }

    /**
     * Represents the nested player1 within a H2H match item.
     */
    public static class Player1DTO {

    }

    /**
     * Represents the nested player2 within a H2H match item.
     */
    public static class Player2DTO {

    }
}
