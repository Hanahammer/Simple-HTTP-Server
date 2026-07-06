import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class SimpleHTTPServer {
   public static String buildPage(){
    Date today = new Date();

    String html = 
        "<html>" +
        "<head>" +
        "<title>My First Java Server</title>" +
        "</head>" +
        "<body>" +
        "<h1>Hello World!</h1>" +
        "<p>Welcome to my first Java web server.</p>" +
        "<p>Today's date is : </p>" +
        "<h2>" + today + "</h2>" +
        "</body>" +
        "</html>";

    return html;
   }

   public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(8081);

        System.out.println("Server started");
        System.out.println("Open your browser and visit : ");
        System.out.println("http://localhost:8081");

        while(true){
            try (Socket socket = server.accept()){
                System.out.println("A client connected!");
                String html = buildPage();

                String httpResponse = 
                    "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/html; charset=UTF-8\r\n" +
                    "\r\n" +
                    html;

                socket.getOutputStream().write(httpResponse.getBytes("UTF-8"));

                System.out.println("Response sent!");
            }
        }
   }
}