import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;
import java.net.URLConnection;

public class url{
    public static void main(String args[]) throws URISyntaxException{
        URI uri1 =new URI("https://bikramsahsudi.com.np");
        URI uri2= new URI ("URN:ISBN:0-39-395-36341-1");

        System.out.println(uri1);
         System.out.println("Authority :"+ uri1.getAuthority());
          System.out.println("fragment :"+ uri1.getFragment());
           System.out.println("Host:"+ uri1.getHost());
            System.out.println("Scheme:"+ uri1.getScheme());
             System.out.println("****************");

              System.out.println(uri2);
            System.out.println("Authority :"+ uri2.getAuthority());
          System.out.println("fragment :"+ uri2.getFragment());
           System.out.println("Host:"+ uri2.getHost());
            System.out.println("Scheme:"+ uri2.getScheme());
    
    }
}