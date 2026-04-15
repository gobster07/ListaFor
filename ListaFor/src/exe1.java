import java.util.Scanner;
public class exe1{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int stud, sum = 0, grade, med;
        System.out.println("Quanto alunos há?");
        stud = in.nextInt();

        for (int i = 0; i<stud; i++){
            System.out.println("Nota : ");
            grade = in.nextInt();
            sum += grade;
        }
        med = sum/stud;
        System.out.println("Média: " + med);
    }
}

