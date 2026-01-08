import java.net.InetAddress;
import java.net.UnknownHostException;

public class IpAddressTest {

    public static void main(String[] args) {
        String ipAddress = "192.168.255.1";  // Replace with the IP address you want to check
        
        try {
            InetAddress address = InetAddress.getByName(ipAddress);
            
            if (address instanceof java.net.Inet4Address) {
                System.out.println(ipAddress + " is an IPv4 address.");
            } else if (address instanceof java.net.Inet6Address) {
                System.out.println(ipAddress + " is an IPv6 address.");
            }
        } catch (UnknownHostException e) {
            System.out.println("Invalid IP address.");
        }
    }
}
