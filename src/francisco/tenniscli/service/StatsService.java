package francisco.tenniscli.service;

import com.google.gson.Gson;
import francisco.tenniscli.api.TennisApiClient;
import francisco.tenniscli.model.Player;
import francisco.tenniscli.model.dto.RankingResponseDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StatsService {
    private final TennisApiClient apiClient;
    private final Gson gson;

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
    public List<Player> getTopPlayers() throws IOException, InterruptedException {
        List<Player> rankings = new ArrayList<>();
        String rawJson = apiClient.getRankings();
        RankingResponseDTO dto = gson.fromJson(rawJson, RankingResponseDTO.class);

        if (dto == null || dto.data == null) return rankings;

        for (int i = 0; i < dto.data.size(); i++) {
            RankingResponseDTO.RankingItemDTO item = dto.data.get(i);

            int id = item.id;
            String name = item.player.name;
            String country = item.player.countryAcr;

            Player player = new Player(id, name, country);
            rankings.add(player);
        }

        return rankings;
    }

}
