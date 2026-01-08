import java.net.InetAddress;
import java.net.UnknownHostException;
public class InitIpv4AndIpv6 {
    public static void main(String[] args) {
        try {
            InetAddress ipv4 = InetAddress.getByName("www.github.com");
            InetAddress ipv6 = InetAddress.getByName("www.youtube.com"); 
            System.out.println("IPv4 Address: " + ipv4.getHostAddress());
            System.out.println("IPv6 Address: " + ipv6.getHostAddress());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}