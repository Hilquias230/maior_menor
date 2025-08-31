import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n1 = 0;
        int n2 = 0;

        for (int i = 0; i < 5; i++){
            System.out.printf("Digite o %sº número: \n", i);
            int number = scanner.nextInt();
            list.add(number);
            list.sort(Comparator.reverseOrder());
            n1 = list.getFirst();
            n2 = list.getLast();

        }
        System.out.printf("O maior é %s e o menor é %s", n1, n2);
    }
}
