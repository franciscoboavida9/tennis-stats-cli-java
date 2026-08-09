package francisco.tenniscli.model.dto;

/**
 * Data Transfer Object (DTO) representing the root JSON response from the RapidAPI  endpoint.
 */
public class ProfileResponseDTO {
    public ProfileItemDTO data;

    /**
     * Represents a single player profile entry.
     */
    public static class ProfileItemDTO {
        public String name;
        public CountryDTO country;
        public InformationDTO information;
    }

    /**
     * Represents a single country entry.
     */
    public static class CountryDTO {
        public String name;
    }

    /**
     * Represents a single player information entry.
     */
    public static class InformationDTO {
        public String turnedPro;
        public String weight;
        public String height;
        public String residence;
        public String plays;
        public String coach;
    }
}
