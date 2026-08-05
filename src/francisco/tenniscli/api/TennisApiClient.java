package francisco.tenniscli.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TennisApiClient {
    private final HttpClient client;
    private final String apiKey;
    private static final String API_HOST = "tennis-api-atp-wta-itf.p.rapidapi.com";
    private static final String RANKINGS_URL = "https://tennis-api-atp-wta-itf.p.rapidapi.com/tennis/v2/atp/ranking/singles/";
    private static final String H2H_URL = "https://tennis-api-atp-wta-itf.p.rapidapi.com/tennis/v2/atp/h2h/matches/%d/%d";
    private static final String PLAYER_INFO_URL = "https://tennis-api-atp-wta-itf.p.rapidapi.com/tennis/v2/atp/player/profile/%d";


    public TennisApiClient() {
        this.client = HttpClient.newHttpClient();
        this.apiKey = System.getenv("TENNIS_KEY");
    }

    /**
     * Executes a GET request to the RapidAPI host.
     *
     * @param url The exact endpoint URL to fetch.
     * @return The raw JSON response body as a String
     * @throws IOException If the network connection drops or the API is unreachable.
     * @throws InterruptedException If the request thread is killed while waiting.
     */
    private String fetchJson(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-rapidapi-key", apiKey)
                .header("x-rapidapi-host", API_HOST)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    /**
     * Fetches the current ATP singles rankings from the API.
     *
     * @return A raw JSON string containing the rankings data.
     * @throws IOException If the network connection drops or the API is unreachable.
     * @throws InterruptedException If the request is interrupted while waiting for a response.
     */
    public String getRankings() throws IOException, InterruptedException {
        return fetchJson(RANKINGS_URL);
    }

    /**
     * Fetches the Head-to-Head match history between two specific players.
     *
     * @param player1Id The RapidAPI ID of the first player.
     * @param player2Id The RapidAPI ID of the second player.
     * @return A raw JSON string containing the H2H data.
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    public String getH2H(int player1Id, int player2Id) throws IOException, InterruptedException {
        String url = String.format(H2H_URL, player1Id, player2Id);
        return fetchJson(url);
    }

    /**
     * Fetches the Player information.
     *
     * @param playerId The RapidAPI ID of the player.
     * @return A raw JSON string containing the player information data.
     * @throws IOException If the network connection drops.
     * @throws InterruptedException If the request is interrupted.
     */
    public String getPlayerInfo(int playerId) throws IOException, InterruptedException {
        String url = String.format(PLAYER_INFO_URL, playerId);
        return fetchJson(url);
    }

}
