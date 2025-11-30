import java.io.*;
import java.net.*;

public class PingService {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Ping Service <host name>");
            return;
        }
        String hostname = args[0];
        try {
            InetAddress inet = InetAddress.getByName(hostname);
            boolean isreachable = inet.isReachable(5000);
            if (isreachable) {
                System.out.println("Host " + hostname + " is reachable");
                System.out.println("IP Address: " + inet.getHostAddress());
            } else {
                System.out.println("Host " + hostname + " is not reachable");
            }
        } catch (UnknownHostException e) {
            System.out.println("Unknown hostname " + hostname);
        } catch (IOException e) {
            System.out.println("Error occurred in pinging host " + hostname + " " + e.getMessage());
        }

    }
}