import java.util.Scanner;
public class exe5 {
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int num, cont, fact = 1, sum = 0;

        System.out.println("Digite um número");
        num = in.nextInt();
        cont = num;
        for (int i = 1; i <= cont ; i++){
            fact *= i;
            sum += num;
            num += -1;
        }
        System.out.println("Fatorial: " + fact);
        System.out.println("Somatório: " + sum);
    }
}
