package francisco.tenniscli.model.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing the root JSON response from the RapidAPI Rankings endpoint.
 */
public class RankingResponseDTO {
    public List<RankingItemDTO> data;

    /**
     * Represents a single ranking entry containing a player's rank position and profile.
     */
    public static class RankingItemDTO {
        @SerializedName("position")
        public int rank;
        public PlayerDTO player;
    }

    /**
     * Represents the nested player within a ranking item.
     */
    public static class PlayerDTO {
        public int id;
        public String name;
        @SerializedName("countryAcr")
        public String country;
    }
}
