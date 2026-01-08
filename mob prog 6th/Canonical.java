import java.net.*;
public class Canonical{
    public static void main(String []args)
    {
        try{
            InetAddress abc=
            InetAddress.getByName("www.youtube.com.np");
            System.out.println(abc.getCanonicalHostName());
        }catch(UnknownHostException e){
            System.out.println("no");
        }
    }
}