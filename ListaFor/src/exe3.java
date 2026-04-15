import java.util.Scanner;
public class exe3 {
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int num, cont;

        System.out.println("Digite um número");
        num = in.nextInt();
        cont = num;
        for (int i = 0; i < cont ; i++){
            num += -1;
            System.out.println(num);
        }
    }
}
