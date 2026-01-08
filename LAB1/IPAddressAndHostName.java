import java.net.*;
import java.net.InetAddress;

public class IPAddressAndHostName {
    public static void main(String[] args) {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("IP Address: " + localHost.getHostAddress());
            System.out.println("Host Name: " + localHost.getHostName());
        } catch (Exception e) {
            System.out.println("Unable to determine local host IP address and host name.");
        }
    }
}
