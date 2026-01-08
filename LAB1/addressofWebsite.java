import java.net.InetAddress;
import java.net.UnknownHostException;

//WAP that print the address of www.tufohss.edu.np
public class addressofWebsite {
    public static void main(String[] args)throws UnknownHostException{
        InetAddress intA = InetAddress.getByName("bikramsahsudi.com.np");
        System.out.println(intA.getHostAddress());
    }
    
}