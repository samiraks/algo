import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        // Читаем входные данные из файла lcs-input.txt
        String X, Y;
        try (BufferedReader reader = new BufferedReader(new FileReader("lcs-input.txt"))) {
            X = reader.readLine().trim();//первая последовательность
            Y = reader.readLine().trim();//вторая последовательность
        }

        int n = X.length();
        int m = Y.length();

        // dp[i][j] — длина НОП для X[0..i-1] и Y[0..j-1]
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Выводим длину наибольшей общей подпоследовательности
        System.out.println(dp[n][m]);
    }
}
