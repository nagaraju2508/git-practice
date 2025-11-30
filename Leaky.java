import java.util.*;

public class Leaky {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the bucket size:");
        int bktsize = sc.nextInt();
        System.out.println("Enter the no of cycles: ");
        int cycles = sc.nextInt();
        System.out.println("Enter the leaky rate");
        int rate = sc.nextInt();

        int stored = 0;
        while (cycles-- > 0) {
            System.out.println("enter the no of packets arriving: ");
            int ip = sc.nextInt();
            if (stored + ip > bktsize) {
                int dropped = (stored + ip) - bktsize;
                System.out.println("Bucket overflow! " + dropped + " packets dropped..");
                stored = bktsize;
            } else {
                stored += ip;
            }
            System.out.println("Packets currently in bucket: " + stored);

            if (stored >= rate) {
                System.out.println("Packets send :" + rate);
                stored -= rate;

            } else {
                System.out.println("Packets sent :" + stored);
                stored = 0;
            }
            System.out.println("Packets left in the remaining to send " + stored);
        }

    }
}
