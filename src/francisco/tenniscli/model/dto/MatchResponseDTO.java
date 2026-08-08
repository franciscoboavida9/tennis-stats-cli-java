package francisco.tenniscli.model.dto;

import com.google.gson.annotations.SerializedName;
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
        public int winnerId;
        public String result;
        public Player1DTO player1;
        public Player2DTO player2;
    }

    /**
     * Represents the nested player1 within a H2H match item.
     */
    public static class Player1DTO {
        public String name;
    }

    /**
     * Represents the nested player2 within a H2H match item.
     */
    public static class Player2DTO {
        public String name;
    }
}
