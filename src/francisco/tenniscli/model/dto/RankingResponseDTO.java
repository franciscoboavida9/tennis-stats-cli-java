package francisco.tenniscli.model.dto;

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
        public int id;
        public int position;
        public PlayerDTO player;
    }

    /**
     * Represents the nested player within a ranking item.
     */
    public static class PlayerDTO {
        public int id;
        public String name;
        public String countryAcr;
    }
}
