import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Problem3 {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
//      String typePath = scanner.nextLine(); // Если нужно через ввод - отткоменитить эту строку
        String path = "src/nums";
        stepsCount(readNums(path));
    }

    public static void stepsCount(List<Integer> list){
        int[] nums = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            nums[i] = list.get(i);
        }
        Arrays.sort(nums);
        int mid;
        if(nums.length % 2 == 0) {
            mid = nums[nums.length / 2];
        } else mid = nums[nums.length / 2 + 1];
        int steps = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] < mid){
                while (nums[i] < mid) {
                    nums[i]++;
                    steps++;
                }
            } else if (nums[i] > mid) {
                while (nums[i] > mid) {
                    nums[i]--;
                    steps++;
                }
            }
        }
        if(steps > 20){
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
            return;
        }
        System.out.println(steps);
    }

    private static List<Integer> readNums(String path) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
        String line;
        List<Integer> list = new ArrayList<>();
        while ((line = bufferedReader.readLine()) != null) {
            list.add(Integer.parseInt(line));
        }
        bufferedReader.close();
        return list;
    }
}
