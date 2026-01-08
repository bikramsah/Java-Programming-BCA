import java.net.URL;
import java.net.URLConnection;

public class ProtocolChecker {

    public static void main(String[] args) {
        String[] protocols = {
                "http", 
                "https", 
                "ftp", 
                "file", 
                "jar", 
                "mailto", 
                "netdoc"
        };

        for (String protocol : protocols) {
            checkProtocolSupport(protocol);
        }
    }

    public static void checkProtocolSupport(String protocol) {
        try {
            URL url = new URL(protocol + "://sahbikram.com.np");
            URLConnection connection = url.openConnection();
            connection.connect();
            System.out.println(protocol + " is supported.");
        } catch (Exception e) {
            System.out.println(protocol + " is not supported.");
        }
    }
}
