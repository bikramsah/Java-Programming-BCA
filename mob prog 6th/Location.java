import java.net.*;
public class Location{
    public static void main(String[]args)
    {
        try{
            String location="https://sahbikram.com.np";
            Url url=new URL (location);
            URLConnection conn = url.openConnection();
            InputStream is = conn.getInputStream();
            BufferedReder br =new BufferedReder(new InputStreamReader(is));
            {
                br.lines().forEach(System.out::println);
            }
       
        }
         catch(IOException ex){
            System.out.println(ex);
        }
    }
}