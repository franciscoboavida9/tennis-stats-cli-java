package francisco.tenniscli.model.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing the root JSON response from the RapidAPI H2H matches endpoint.
 */
public class MatchResponseDTO {
    public List<MatchItemDTO> data;

    /**
     * Represents a single match entry.
     */
    public static class MatchItemDTO {
        public String date;
        @SerializedName("match_winner")
        public int winnerId;
        public String result;
        public PlayerDTO player1;
        public PlayerDTO player2;
    }

    /**
     * Represents a nested player within a H2H match item.
     */
    public static class PlayerDTO {
        public String name;
    }

}
