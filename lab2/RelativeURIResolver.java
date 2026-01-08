import java.net.URI;
import java.net.URISyntaxException;

public class RelativeURIResolver {

    public static void main(String[] args) {
        try {
            // Base URI
            String baseUriString = "https://bikramsahsudi.com.np/#teams";
            URI baseUri = new URI(baseUriString);
            
            // Relative URI
            String relativeUriString = "bikram/file.txt";
            URI relativeUri = new URI(relativeUriString);
            
            // Resolve the relative URI against the base URI
            URI resolvedUri = baseUri.resolve(relativeUri);
            
            // Print the resolved URI
            System.out.println("Base URI: " + baseUri);
            System.out.println("Relative URI: " + relativeUri);
            System.out.println("Resolved URI: " + resolvedUri);
            
        } catch (URISyntaxException e) {
            System.out.println("Invalid URI syntax: " + e.getMessage());
        }
    }
}
