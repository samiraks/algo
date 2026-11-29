import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Чтение файла
        BufferedReader br = new BufferedReader(new FileReader("lis-input.txt"));

        String firstLine = br.readLine();
        if (firstLine == null || firstLine.trim().isEmpty()) return;
        int n = Integer.parseInt(firstLine.trim());

        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken()); // Достаем очередное число, превращаем в int и кладем в массив
        }
        br.close();

        int[] dp = new int[n]; // хранит максимальную длину возрастающей подпоследовательности,
        // которая ОБЯЗАТЕЛЬНО заканчивается на текущем элементе a[i]
        int[] prev = new int[n];// хранит ИНДЕКС предыдущего элемента в самой длинной цепочке
        // Нужен чтобы потом пройти назад и восстановить саму последовательность
        Arrays.fill(dp, 1); //заполняем весь массив dp единицами
        Arrays.fill(prev, -1); // Изначально хз откуда пришли (предыдущего элемента нет), поэтому пишем -1

        int maxLen = 1; // Переменная для хранения длины самой длинной найденной цепочки
        int bestEnd = 0; // Индекс (позиция в массиве), на котором заканчивается самая длинная цепочка

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (a[i] > a[j]) {
                    // Если можем продлить, и это дает строго большую длину
                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        prev[i] = j;
                    }
                    // Если длины равны, мы НЕ обновляем prev[i].
                    // Благодаря этому сохраняется самый первый (самый левый) вариант
                }
            }
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                bestEnd = i;
            } else if (dp[i] == maxLen) {
                // Если нашли еще одну последовательность такой же длины,
                // можно оставить первую (или обновить на последнюю - зависит от задачи).
                // В данном случае оставляем первую, чтобы не ломать ответ.
            }
        }

        // Восстановление ответа
        int[] res = new int[maxLen];
        int curr = bestEnd;
        for (int i = maxLen - 1; i >= 0; i--) {
            res[i] = a[curr];
            curr = prev[curr];
        }

        // Запись в файл
        BufferedWriter bw = new BufferedWriter(new FileWriter("lis-output.txt"));
        bw.write(String.valueOf(maxLen));
        bw.newLine();
        for (int i = 0; i < maxLen; i++) {
            bw.write(String.valueOf(res[i]));
            if (i < maxLen - 1) bw.write(" ");
        }
        bw.newLine();
        bw.close();
    }
}
