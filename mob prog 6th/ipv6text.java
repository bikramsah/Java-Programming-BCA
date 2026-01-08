import java.net.InetAddress;
import java.net.UnknownHostException;
public class ipv6text {
    public static void main(String[] args) {
        try {
            InetAddress[] addr = InetAddress.getAllByName("www.youtube.com"); 
            for(InetAddress address:addr)
            {
                if(address instanceof java.net.Inet6Address){
                    System.out.println(address.getHostAddress());

                }
            }
        
            
        }
        catch(UnknownHostException e)
               {
                    System.out.println("unknown host");
               }

            
    }
}
          
        