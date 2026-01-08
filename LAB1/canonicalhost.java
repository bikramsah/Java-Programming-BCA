import java.net.*;
public class canonicalhost{
    public static void main(String[] args){
        try{
            InetAddress address=InetAddress.getLocalHost();
            String hostname = address.getCanonicalHostName();
            System.out.println(hostname);
        }catch(UnknownHostException e){
            System.out.println("Could not find this computer's address.");
            
        }
    }
}