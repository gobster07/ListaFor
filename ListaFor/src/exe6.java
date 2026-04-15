import java.util.Scanner;
import java.lang.String;
public class exe6 {
    public static void main() {
        Scanner in = new Scanner(System.in);
        int count = 0;
        String word;
        System.out.println("Digite uma palavra");
        word = in.nextLine();

        for (int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(c == 'a'){
                count++;
            }
        }
        System.out.println("Número de a: " + count);
    }

}
