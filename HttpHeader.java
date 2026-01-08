import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class HttpHeader {
    public static void main(String[] args) {
        try {
            // URL to connect to
            URL url = new URL("https://sabinrokka.com.np/");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Connect to the URL
            connection.connect();

            // Get all headers
            Map<String, List<String>> headers = connection.getHeaderFields();

            // Print all headers
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                String headerName = entry.getKey();
                List<String> headerValues = entry.getValue();

                System.out.println((headerName != null ? headerName : "Status") + ": " + String.join(", ", headerValues));
            }

            // Disconnect the connection
            connection.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
