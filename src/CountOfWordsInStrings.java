import java.util.Scanner;

public class CountOfWordsInStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split("s+");
        int count = word.length;
        System.out.println(count);
        sc.close();
    }
}
