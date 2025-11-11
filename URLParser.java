import java.util.Scanner;

public class URLParser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a URL: ");
        String url = sc.nextLine();

        if (url.startsWith("http://")) {
            url = url.substring(7);
        } else if (url.startsWith("https://")) {
            url = url.substring(8);
        }


        if (url.startsWith("www.")) {
            url = url.substring(4);
        }


        int slashIndex = url.indexOf('/');
        if (slashIndex != -1) {
            url = url.substring(0, slashIndex);
        }

        System.out.println("Domain name: " + url);

    }
}
