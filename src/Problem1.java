import java.util.*;
import java.util.Scanner;
import java.util.stream.Stream;

public class Problem1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        int n1= scanner.nextInt(); // Если нужно через ввод - отткоменитить эту строку
//        int m1 = scanner.nextInt(); // Если нужно через ввод - отткоменитить эту строку
//        int n2 = scanner.nextInt(); // Если нужно через ввод - отткоменитить эту строку
//        int m2 = scanner.nextInt(); // Если нужно через ввод - отткоменитить эту строку
        int n1 = 6, m1 = 3, n2 = 5, m2 = 4;
        for(int b: sumPath(findPath(n1, m1), findPath(n2, m2))){
            System.out.print(b);
        }

    }
    public static List<Integer> sumPath(List<Integer> pathOne, List<Integer> pathTwo) {
        return Stream.concat(pathOne.stream(), pathTwo.stream()).toList();
    }
    public static List<Integer> findPath(int n, int m) {
        List<Integer> result = new ArrayList<>();
        int start = 1;
        result.add(start);
        while (true) {
            int end = (start + m - 1) % n;
            if (end == 0) {
                end = n;
            }
            if (end == 1) {
                break;
            }
            start = end;
            result.add(start);
        }
        return result;
    }
}

