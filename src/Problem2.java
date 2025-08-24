import java.io.*;
import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
//        String ellipseFile = scanner.nextLine().trim(); // Если нужно через ввод - отткоменитить эту строку
//        String pointsFile = scanner.nextLine().trim(); // Если нужно через ввод - отткоменитить эту строку
        try (Scanner scanner = new Scanner(System.in)) {
            String ellipseFile = "src/text";
            String pointsFile = "src/dots";
            double[] ellipse = readEllipse(ellipseFile);
            double midX = ellipse[0];
            double midY = ellipse[1];
            double radX = ellipse[2];
            double radY = ellipse[3];
            List<double[]> dots = readPoints(pointsFile);
            final double EPSILON = 1e-10;
            for (double[] dot : dots) {
                double x = dot[0];
                double y = dot[1];
                double dotPosition = Math.pow(x - midX, 2) / (radX * radX) +
                        Math.pow(y - midY, 2) / (radY * radY);

                if (Math.abs(dotPosition - 1) < EPSILON) {
                    System.out.println("0");
                } else if (dotPosition < 1) {
                    System.out.println("1");
                } else {
                    System.out.println("2");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден - " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка формата чисел в файле: " + e.getMessage());
        }
    }

    private static double[] readEllipse(String path) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
        String[] cen = bufferedReader.readLine().split(" ");
        String[] rad = bufferedReader.readLine().split(" ");
        bufferedReader.close();
        if (cen.length < 2 || rad.length < 2) {
            throw new IOException("Неверный формат файла эллипса");
        }
        return new double[]{
                Double.parseDouble(cen[0]),
                Double.parseDouble(cen[1]),
                Double.parseDouble(rad[0]),
                Double.parseDouble(rad[1])
        };
    }

    private static List<double[]> readPoints(String path) throws IOException {
        List<double[]> dots = new ArrayList<>();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
        String line;

        while ((line = bufferedReader.readLine()) != null) {
            String[] coords = line.trim().split(" ");
            if (coords.length >= 2) {
                dots.add(new double[]{
                        Double.parseDouble(coords[0]),
                        Double.parseDouble(coords[1])
                });
            }
        }
        bufferedReader.close();
        if (dots.isEmpty()) {
            throw new IOException("Файл с точками пуст");
        }
        return dots;
    }
}