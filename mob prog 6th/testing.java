import java.net.*;
public class testing{
    public static void main(String[]a){
        try{
            InetAddress net =InetAddress.getByName("www.facebook.com");
             if(net.isReachable(500))
            System.out.println("sucess");
            else
            System.out.println("failed");
        }
        catch(Exception e){
            System.out.println("some other mistakesss");

        }
    }
}