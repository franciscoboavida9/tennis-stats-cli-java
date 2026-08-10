package francisco.tenniscli.service;

import com.google.gson.Gson;
import francisco.tenniscli.api.TennisApiClient;
import francisco.tenniscli.model.Match;
import francisco.tenniscli.model.Player;
import francisco.tenniscli.model.PlayerProfile;
import francisco.tenniscli.model.dto.MatchResponseDTO;
import francisco.tenniscli.model.dto.ProfileResponseDTO;
import francisco.tenniscli.model.dto.RankingResponseDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Responsible for organizing data between the external API and the application.
 * Fetches raw JSON via the TennisApiClient, deserializing it using DTOs, and mapping it to clean Domain Models
 */
public class StatsService {
    private final TennisApiClient apiClient;
    private final Gson gson;
    private final Map<String, Player> playerCache;

    public StatsService () {
        apiClient = new TennisApiClient();
        gson = new Gson();
        playerCache = new HashMap<>();
    }

    /**
     * Sets a list of Players organized by ATP ranking
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    private void initializeRankings() throws IOException, InterruptedException {
        String rawJson = apiClient.getRankings();
        RankingResponseDTO dto = gson.fromJson(rawJson, RankingResponseDTO.class);

        for (int i = 0; i < dto.data.size(); i++) {
            RankingResponseDTO.RankingItemDTO item = dto.data.get(i);
            int rank = item.rank;
            int id = item.player.id;
            String name = item.player.name;
            String country = item.player.country;

            Player player = new Player(id, rank, name, country);
            playerCache.put(player.getName().toLowerCase(), player);
        }
    }

    public Player getPlayerRanking(String playerName) throws IOException, InterruptedException {
        if (playerCache.isEmpty())
            initializeRankings();

        return playerCache.get(playerName.toLowerCase());
    }

    private int findPlayerIdByName (String playerName) throws IOException, InterruptedException {
        Player p = getPlayerRanking(playerName);
        if (p == null) return -1;

        return p.getId();
    }

    /**
     * Gets summary of last matches between two players.
     * @param player1 The name of the first player.
     * @param player2 The name of the second player.
     * @return The list of Matches.
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    public List<Match> getH2H(String player1, String player2) throws IOException, InterruptedException {
        List<Match> matches = new ArrayList<>();

        int player1Id = findPlayerIdByName(player1);
        if (player1Id == -1) return null;

        int player2Id = findPlayerIdByName(player2);
        if (player2Id == -1) return null;

        String rawJson = apiClient.getH2H(player1Id, player2Id);
        MatchResponseDTO dto = gson.fromJson(rawJson, MatchResponseDTO.class);
        if (dto == null || dto.data == null) return matches;

        for (int i = 0; i < dto.data.size(); i++) {
            MatchResponseDTO.MatchItemDTO item = dto.data.get(i);
            String date = (item.date != null) ? item.date : "No Date";
            String result = (item.result != null) ? item.result : "No Result";

            String winnerName = "Unknown Player";
            if (item.player1 != null && item.player1.name != null) {
                winnerName = item.player1.name;
            }

            Match match = new Match(date, winnerName, result);
            matches.add(match);
        }

        return matches;
    }

    /**
     * Fetches detailed information about a player.
     * @param playerName The name of the player to be searched.
     * @return The player object.
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    public PlayerProfile getPlayerInfo(String playerName) throws IOException, InterruptedException {
        int playerId = findPlayerIdByName(playerName);
        if (playerId == -1) return null;

        String rawJson = apiClient.getPlayerInfo(playerId);
        ProfileResponseDTO dto = gson.fromJson(rawJson, ProfileResponseDTO.class);
        if (dto == null || dto.data == null) return null;

        ProfileResponseDTO.ProfileItemDTO item = dto.data;
        String name = item.name;
        String country = item.country.name;
        String turnedPro = item.information.turnedPro;
        String plays = item.information.plays;
        String height = item.information.height;
        String weight = item.information.weight;
        String residence = item.information.residence;
        String coach = item.information.coach;

        return new PlayerProfile(name, country, turnedPro, plays, height, weight, residence, coach);
    }

}
