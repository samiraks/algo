import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder result = new StringBuilder();
        HashMapImpl<String> map = new HashMapImpl<>();

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                break;   // пустая строка = конец ввода (в IDEA: Enter на пустой строке)
            }

            StringTokenizer st = new StringTokenizer(line);
            String cmd = st.nextToken();
            String key = st.nextToken();

            switch (cmd) {
                case "put" -> {
                    String value = st.nextToken();
                    map.put(key, value);
                }
                case "get" -> result.append(map.getValue(key)).append('\n');
                case "delete" -> map.delete(key);
            }
        }

        System.out.print(result);
    }
}
