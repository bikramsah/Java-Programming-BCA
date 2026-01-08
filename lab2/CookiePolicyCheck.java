import java.net.HttpCookie;
import java.util.List;

public class CookiePolicyCheck {
    public static void main(String[] args) {
        // Example cookies
        List<HttpCookie> cookies = List.of(
            new HttpCookie("session", "abc123"),
            new HttpCookie("tracking", "xyz789")
        );

        // Example domains
        String[] domains = {"sahbikram.com.np", "government.gov"};

        // Check cookies policy
        for (String domain : domains) {
            for (HttpCookie cookie : cookies) {
                if (domain.endsWith(".gov")) {
                    System.out.println("Cookie from " + domain + " is blocked.");
                } else {
                    System.out.println("Cookie from " + domain + " is allowed.");
                }
            }
        }
    }
}
