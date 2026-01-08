import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPCharacteristics {

    public static void main(String[] args) {
        String ipAddress = "192.170.2.11";  // Replace with the IP address you want to check
        
        try {
            InetAddress address = InetAddress.getByName(ipAddress);
            
            // Check if the address is IPv4 or IPv6
            if (address instanceof java.net.Inet4Address) {
                System.out.println(ipAddress + " is an IPv4 address.");
            } else {
                System.out.println(ipAddress + " is not ip4 address.");
            }
            
            // Check address characteristics
            String[] types = {"loopback", "multicast", "link-local", "site-local", "global"};
boolean[] checks = {
    address.isLoopbackAddress(), 
    address.isMulticastAddress(), 
    address.isLinkLocalAddress(), 
    address.isSiteLocalAddress(),
    !address.isSiteLocalAddress() && !address.isLinkLocalAddress() && !address.isLoopbackAddress()
};

for (int i = 0; i < types.length; i++) {
    System.out.printf("%s is %sa %s address.%n", ipAddress, checks[i] ? "" : "not ", types[i]);
}

        } catch (UnknownHostException e) {
            System.out.println("Invalid IP address.");
        }
    }
}
