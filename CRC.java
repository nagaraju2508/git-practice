import java.util.Scanner;

public class CRC {
    public static void xorOP(char[] a, char[] b, int n) {
        for (int i = 0; i < n; i++)
            a[i] = (a[i] == b[i]) ? '0' : '1';
    }

    public static String Crc(String data, String gen) {
        int dl = data.length();
        int gl = gen.length();
        char[] temp = new char[gl + dl];
        char[] rem = new char[gl + 1];
        char[] genArr = gen.toCharArray();
        for (int i = 0; i < dl; i++)
            temp[i] = data.charAt(i);
        for (int i = dl; i < dl + gl - 1; i++)
            temp[i] = '0';
        for (int i = 0; i < gl; i++) {
            rem[i] = temp[i];
            rem[gl] = '\0';
        }
        for (int i = 0; i < dl; i++) {
            if (rem[0] == '1')
                xorOP(rem, genArr, gl);
            for (int j = 0; j < gl - 1; j++)
                rem[j] = rem[j + 1];
            rem[gl - 1] = temp[i + gl];
        }
        String crc = "";
        for (int i = 0; i < gl - 1; i++)
            crc += rem[i];
        return crc;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the data to be transmitted: ");
        String data = sc.next();
        System.out.println("Enter the generating polynomial: ");
        String gen = sc.next();
        String crc = Crc(data, gen);
        String finaldata = data + crc;
        System.out.println("Sent data: " + finaldata);
        System.out.println("Enter the received data: ");
        String rec = sc.next();
        String check = Crc(rec, gen);
        System.out.println(check);
        boolean noError = check.chars().allMatch(c -> c == '0');
        System.out.println(noError ? "No error detected" : "Error detected");
        sc.close();
    }
}