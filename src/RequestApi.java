import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RequestApi {
    public String search(String username) {
        String baseURL = "https://api.github.com/users/" + username + "/events";
        StringBuilder response = new StringBuilder();

        try {
            URL url = new URL(baseURL);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Java CLI App");

            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

            }  else {
                System.out.println("Erro: código HTTP " + responseCode);
            }

        } catch (IOException e) {
            throw new RuntimeException("Falha na requisição à API: " + e.getMessage());
        }

        return response.toString();
    }
}
