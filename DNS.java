import java.net.*;
import java.util.*;

public class DNS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Domain or IP address: ");
        String str = sc.nextLine();
        try {
            InetAddress inet = InetAddress.getByName(str);
            System.out.println("The Host Name: " + inet.getHostName());
            System.out.println("The Host Address: " + inet.getHostAddress());

        } catch (UnknownHostException e) {
            System.out.println("Unknown Host address or name: " + str);
        }

    }
}
