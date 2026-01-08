import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader; 
import java.net.HttpURLConnection;
import java.net.URL;
public class PrintHttpHeaders {

    public static void main(String[] args) {
        String urlString = "http://example.com"; // Replace this with the URL of the website you want to retrie
            try {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                // Set request method (GET by default)
                connection.setRequestMethod("GET");
                // Get the response code to check if the request was successful
                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    // Get the headers
                        System.out.println("HTTP Response Headers:");
                        connection.getHeaderFields().forEach((key, value) -> {
                        if (key != null) {
                            System.out.println(key + ":" + value);
                        }
                    });
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                        System.out.println("\nHTTP Response Content:");
                        String line;
                        while ((line = reader.readLine()) != null) {
                            System.out.println(line);
                        }
                    }
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                }
             } 
            else {
                System.out.println("HTTP request failed with response code: + responseCode);
                }
                    // Disconnect the connection
                    connection.disconnect();
                     } catch (IOException e) {
                e.printStackTrace();
            }
         
    }
        
        

