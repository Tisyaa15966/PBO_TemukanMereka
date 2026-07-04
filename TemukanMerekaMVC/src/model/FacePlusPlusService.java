package model;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

// --- 4. SERVICE API CLOUD FACE++ ---
public class FacePlusPlusService {
    private final String API_KEY = "lJKAegPwNDY4nfXukisMvcZZxMKvs3Dl";
    private final String API_SECRET = "_d1RWvVdMXSU0flqlb2l9vTF2zxQm5M7";
    private final String API_URL = "https://api-us.faceplusplus.com/facepp/v3/compare";

    public double hitungKemiripan(String url1, String url2) throws Exception {
        URL url = new URL(API_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setDoOutput(true);
        conn.setConnectTimeout(15000); 
        conn.setReadTimeout(15000);

        String parameter = "api_key=" + API_KEY 
                + "&api_secret=" + API_SECRET 
                + "&image_url1=" + url1 
                + "&image_url2=" + url2;

        try (OutputStream os = conn.getOutputStream()) {
            os.write(parameter.getBytes("UTF-8"));
            os.flush();
        }

        int responseCode = conn.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            String jsonResult = response.toString();
            if (jsonResult.contains("confidence")) {
                // Perbaikan ekstraksi string JSON agar aman dari kendala spasi/format token
                int startIndex = jsonResult.indexOf("\"confidence\"") + 12;
                startIndex = jsonResult.indexOf(":", startIndex) + 1;
                int endIndex = jsonResult.indexOf(",", startIndex);
                if (endIndex == -1 || endIndex < startIndex) {
                    endIndex = jsonResult.indexOf("}", startIndex);
                }
                String scoreStr = jsonResult.substring(startIndex, endIndex).trim().replace("}", "").replace("]", "");
                return Double.parseDouble(scoreStr); 
            }
        } else {
            throw new Exception("Error API Server (Code: " + responseCode + ")");
        }
        return 0.0;
    }
}