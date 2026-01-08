import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.List;

public class SimpleCookieStore {
    private List<HttpCookie> cookieStore;

    public SimpleCookieStore() {
        cookieStore = new ArrayList<>();
    }

    // Method to add a cookie
    public void addCookie(HttpCookie cookie) {
        cookieStore.add(cookie);
        System.out.println("Cookie added: " + cookie);
    }

    // Method to read all cookies
    public List<HttpCookie> getCookies() {
        return new ArrayList<>(cookieStore); // Return a copy to prevent external modification
    }

    // Method to delete a cookie by name
    public void deleteCookie(String cookieName) {
        cookieStore.removeIf(cookie -> cookie.getName().equals(cookieName));
        System.out.println("Cookie deleted: " + cookieName);
    }

    public static void main(String[] args) {
        SimpleCookieStore cookieStore = new SimpleCookieStore();

        // Adding cookies
        HttpCookie cookie1 = new HttpCookie("session", "Sakigoni2");
        HttpCookie cookie2 = new HttpCookie("user", "bikram-sah");
        cookieStore.addCookie(cookie1);
        cookieStore.addCookie(cookie2);

        // Reading cookies
        System.out.println("Current cookies:");
        for (HttpCookie cookie : cookieStore.getCookies()) {
            System.out.println(cookie);
        }

        // Deleting a cookie
        cookieStore.deleteCookie("session");

        // Reading cookies after deletion
        System.out.println("Cookies after deletion:");
        for (HttpCookie cookie : cookieStore.getCookies()) {
            System.out.println(cookie);
        }
    }
}
