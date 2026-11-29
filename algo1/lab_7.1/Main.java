import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        // ===== 1. ЧТЕНИЕ ВХОДНЫХ ДАННЫХ =====
        BufferedReader br = new BufferedReader(new FileReader("roguelike-input.csv"));

        // Каждая строка файла превращается в массив int[] (одна строка сетки)
        List<int[]> rows = new ArrayList<>();

        // readLine() возвращает null в конце файла — это условие выхода из цикла
        for (String line; (line = br.readLine()) != null; )
            if (!line.isBlank())  // пропускаем пустые строки (на случай лишних переводов)
                rows.add(
                        Arrays.stream(line.split(";"))           // разбиваем по ';'
                                .mapToInt(s -> Integer.parseInt(s.trim())) // "  -3 " -> -3
                                .toArray()                         // собираем в int[]
                );
        br.close();

        // ===== 2. РАЗМЕРЫ СЕТКИ =====
        int n = rows.size();          // количество строк (движение вниз)
        int m = rows.get(0).length;   // количество столбцов (движение вправо)

        // Преобразуем List<int[]> в обычный двумерный массив
        int[][] g = rows.toArray(new int[0][]);

        // ===== 3. ДИНАМИЧЕСКОЕ ПРОГРАММИРОВАНИЕ =====
        long[][] dp = new long[n][m];

        // База: стартовая клетка
        dp[0][0] = g[0][0];

        // Первая строка: попасть в (0,j) можно только справа → накапливаем сумму
        for (int j = 1; j < m; j++) {
            dp[0][j] = dp[0][j - 1] + g[0][j];
        }
        // Первый столбец: попасть в (i,0) можно только сверху → накапливаем сумму
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0] + g[i][0];
        }
        // Основная часть: для каждой клетки берём лучший из двух путей
        // (сверху или слева) и прибавляем монеты текущей клетки
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++){
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + g[i][j];
                }
        }

        // ===== 4. ВОССТАНОВЛЕНИЕ ПУТИ =====
        StringBuilder path = new StringBuilder();

        for (int i = n-1, j = m-1; i > 0 || j > 0; ) {
            // Условие j > 0 — чтобы не выйти за левую границу
            // (i == 0 || ...) — на верхней строке идти сверху нельзя, только справа
            if (j > 0 && (i == 0 || dp[i][j-1] >= dp[i-1][j])) {
                path.append('R'); // пришли справа → шаг вправо
                j--;
            } else {
                path.append('D'); // пришли сверху → шаг вниз
                i--;
            }
        }

        // Путь собран от конца к началу — переворачиваем
        path.reverse();

        // ===== 5. ЗАПИСЬ РЕЗУЛЬТАТА =====
        // Формат: первая строка — максимум монет, вторая — путь из R/D
        try (PrintWriter out = new PrintWriter("roguelike-output.txt")) {
            out.println(dp[n-1][m-1]);
            out.println(path);
        }
    }
}
