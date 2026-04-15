import java.util.Scanner;
import java.lang.String;
import java.util.StringTokenizer;
public class exe7 {
    public static void main() {
        Scanner in = new Scanner(System.in);
        int a = 0, e = 0, o = 0, u = 0, i =0;
        String word;
        System.out.println("Digite uma palavra");
        word = in.nextLine();
        StringTokenizer st = new StringTokenizer(word);

        for (int f = 0; f < word.length(); f++){
            char c = word.charAt(f);
            if(c == 'a'){
                a++;
            } else if (c == 'e') {
                e++;
            }
            else if (c == 'i') {
                i++;
            }
            else if (c == 'o') {
                o++;
            }
            else if (c == 'u') {
                u++;
            }
        }
        System.out.println("Número de a: " + a);
        System.out.println("Número de e: " + e);
        System.out.println("Número de i: " + i);
        System.out.println("Número de o: " + o);
        System.out.println("Número de u: " + u);
        System.out.println("palavras :" + st.countTokens());
    }
}
