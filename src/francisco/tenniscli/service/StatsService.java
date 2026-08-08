package francisco.tenniscli.service;

import com.google.gson.Gson;
import francisco.tenniscli.api.TennisApiClient;
import francisco.tenniscli.model.Match;
import francisco.tenniscli.model.Player;
import francisco.tenniscli.model.dto.MatchResponseDTO;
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
    private final Map<String, Integer> playerId = new HashMap<>();

    public StatsService () {
        apiClient = new TennisApiClient();
        gson = new Gson();
    }

    /**
     *  Returns a list of Players organized by ATP ranking
     * @return a list of Players
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    public List<Player> getRankings() throws IOException, InterruptedException {
        List<Player> rankings = new ArrayList<>();

        String rawJson = apiClient.getRankings();
        RankingResponseDTO dto = gson.fromJson(rawJson, RankingResponseDTO.class);
        if (dto == null || dto.data == null) return rankings;

        for (int i = 0; i < dto.data.size(); i++) {
            RankingResponseDTO.RankingItemDTO item = dto.data.get(i);
            int id = item.player.id;
            String name = item.player.name;
            String country = item.player.country;

            Player player = new Player(id, name, country);
            rankings.add(player);
            playerId.put(player.getName().toLowerCase(), player.getId());
        }

        return rankings;
    }

    public int findPlayerIdByName (String player) throws IOException, InterruptedException {
        return playerId.get(player);
    }

    public List<Match> getH2H(String player1, String player2) throws IOException, InterruptedException {
        List<Match> matches = new ArrayList<>();

        int player1Id = findPlayerIdByName(player1);
        int player2Id = findPlayerIdByName(player2);
        String rawJson = apiClient.getH2H(player1Id, player2Id);

        MatchResponseDTO dto = gson.fromJson(rawJson, MatchResponseDTO.class);
        if (dto == null || dto.data == null) return matches;

        for (int i = 0; i < dto.data.size(); i++) {
            MatchResponseDTO.MatchItemDTO item = dto.data.get(i);
            int winnerId = item.winnerId;
            String date = item.date;
            String result = item.result;
            String player1Name = item.player1.name;
            String player2Name = item.player2.name;

            Match match = new Match(winnerId, date, result, player1Name, player2Name);
            matches.add(match);
        }

        return matches;
    }
}
