import java.net.*;
import java.util.*;

public class  gettermethod {
    public static void main(String[] args) {
        try {
            NetworkInterface in = NetworkInterface.getByName("lo");
            Enumeration<InetAddress> enu = in.getInetAddresses();
            while (enu.hasMoreElements()) {
                InetAddress inetAddress = enu.nextElement();
                String hostname = inetAddress.getHostName();
                System.out.println("Host: " + hostname);
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }
}
