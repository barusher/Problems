import java.util.*;
import java.util.stream.Stream;

public class Problem1 {
    public static void main(String[] args) {
        if (args.length < 4) {
            System.out.println("Для запуска программы используйте команды: " +
                    "cd src" +
                    "javac Problem1.java" +
                    "java Problem1 <n1> <m1> <n2> <m2>");
            return;
        }
        try {
            int n1 = Integer.parseInt(args[0]);
            int m1 = Integer.parseInt(args[1]);
            int n2 = Integer.parseInt(args[2]);
            int m2 = Integer.parseInt(args[3]);
            List<Integer> path1 = findPath(n1, m1);
            List<Integer> path2 = findPath(n2, m2);
            List<Integer> combinedPath = sumPath(path1, path2);
            for (int i = 0; i < combinedPath.size(); i++) {
                System.out.print(combinedPath.get(i));
                if (i < combinedPath.size() - 1) {
                    System.out.print(" ");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: Все аргументы должны быть целыми числами");
        }
    }

    public static List<Integer> sumPath(List<Integer> pathOne, List<Integer> pathTwo) {
        return Stream.concat(pathOne.stream(), pathTwo.stream()).toList();
    }

    public static List<Integer> findPath(int n, int m) {
        List<Integer> result = new ArrayList<>();
        if (n <= 0 || m <= 0) {
            return result;
        }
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