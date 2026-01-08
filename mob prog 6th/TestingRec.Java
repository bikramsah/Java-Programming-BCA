import java.net.*;
public class TestingRec{
    public static void main(String[]a){
        try{
            InetAddress net=InetAddress getmyName("www.github.com");
            if(net isReachable(100))
            System.out.println("sucess");
            else
            System.out.println("failed");

        }
        catch(Exception e){

        }
    }
}