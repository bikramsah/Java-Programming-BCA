import java.net.URL;

public class URLSplitter {
    public static void main(String[] args) {
        try {
            // Example URL
            String urlString = "https://sahbikram.com.np";
            
            // Create a URL object
            URL url = new URL(urlString);
            
            // Splitting the URL into parts
            String protocol = url.getProtocol();
            String host = url.getHost();
            int port = url.getPort();
            String path = url.getPath();
            String query = url.getQuery();
            String fragment = url.getRef();
            
            // Displaying the parts of the URL
            System.out.println("URL: " + urlString);
            System.out.println("Protocol: " + protocol);
            System.out.println("Host: " + host);
            System.out.println("Port: " + (port == -1 ? "default" : port));
            System.out.println("Path: " + path);
            System.out.println("Query: " + query);
            System.out.println("Fragment: " + fragment);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
