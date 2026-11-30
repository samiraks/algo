import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class HashMapImpl<V> implements HashMap<String, V> {

    private static final int TABLE_SIZE = 300007;
    private static final int A = 31;

    /**
     * Пара "ключ-значение" — элемент цепочки.
     */
    private static class Pair<V> {
        String key;
        V value;

        Pair(String key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * Таблица: список из TABLE_SIZE связных списков-пар.
     * Индекс списка = хеш ключа.
     */
    private final ArrayList<LinkedList<Pair<V>>> table;

    public HashMapImpl() {
        table = new ArrayList<>(TABLE_SIZE);
        // ВАЖНО: ArrayList изначально пустой, нужно создать в нем TABLE_SIZE списков.
        // Иначе будет NullPointerException при обращении к table.get(index).
        for (int i = 0; i < TABLE_SIZE; i++) {
            table.add(new LinkedList<>());
        }
    }

    /**
     * Алгоритм хеширования строк.
     *
     * @param value ключ, по которому сохранится значение в хэш-таблицу
     * @return значение хэша (индекс в таблице)
     */
    private long hashByString(String value) {
        long hash = 0;
        for (Character ch : value.toCharArray()) {
            hash = (hash * A + ch) % TABLE_SIZE;
        }
        return hash;
    }

    @Override
    public void put(String key, V value) {
        int index = (int) hashByString(key);        // 1. считаем хеш → номер списка
        LinkedList<Pair<V>> chain = table.get(index); // 2. берём цепочку

        // 3. ищем пару с таким ключом в цепочке
        for (Pair<V> pair : chain) {
            if (pair.key.equals(key)) {
                pair.value = value;  // ключ нашёлся → перезаписываем значение
                return;
            }
        }

        // 4. ключа не было → добавляем новую пару в цепочку
        chain.add(new Pair<>(key, value));
    }

    @Override
    public V getValue(String key) {
        int index = (int) hashByString(key);
        LinkedList<Pair<V>> chain = table.get(index);

        for (Pair<V> pair : chain) {
            if (pair.key.equals(key)) {
                return pair.value;   // нашли → возвращаем значение
            }
        }
        return null;                 // не нашли → null
    }

    @Override
    public V delete(String key) {
        int index = (int) hashByString(key);
        LinkedList<Pair<V>> chain = table.get(index);

        // идём по цепочке через итератор, чтобы безопасно удалить
        Iterator<Pair<V>> it = chain.iterator();
        while (it.hasNext()) {
            Pair<V> pair = it.next();
            if (pair.key.equals(key)) {
                it.remove();         // удаляем пару из списка
                return pair.value;   // возвращаем удалённое значение
            }
        }
        return null;                 // ключа не было
    }
}
