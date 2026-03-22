import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

import org.tpo.hashtable.HashTable;

import java.util.List;

class HashTableTest {

    // Простая вставка без коллизий

    @Test
    void testInsertNoCollision() {
        HashTable ht = new HashTable(10);

        boolean result = ht.insert(5);

        assertTrue(result);
        assertEquals(1, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_5",
            "PROBE_INDEX_5",
            "INSERT_EMPTY_CELL",
            "INSERT_SUCCESS"
        ), trace, "Неверная последовательность характерных точек для вставки без коллизии");
    }

    // Вставка с коллизией и линейным пробированием

    @Test
    void testInsertWithCollision() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.clearTrace();

        boolean result = ht.insert(5);

        assertTrue(result);
        assertEquals(2, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "INSERT_EMPTY_CELL",
            "INSERT_SUCCESS"
        ), trace, "Неверная последовательность при коллизии с линейным пробированием");
    }

    // Циклическое пробирование

    @Test
    void testCyclicProbing() {
        HashTable ht = new HashTable(5);

        ht.insert(3);
        ht.insert(4);
        ht.insert(10);
        ht.insert(6);
        ht.clearTrace();

        // hash(8) = 3 -> index 3 занято -> 4 занято -> 0 занято -> 1 занято -> 2 пусто
        boolean result = ht.insert(8);

        assertTrue(result);
        assertEquals(5, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_3",
            "PROBE_INDEX_3",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_4",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_0",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_2",
            "INSERT_EMPTY_CELL",
            "INSERT_SUCCESS"
        ), trace, "Неверная последовательность при циклическом пробировании");
    }

    // Вставка с использованием tombstone

    @Test
    void testInsertWithTombstone() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.insert(5);
        ht.delete(10);
        ht.clearTrace();

        // hash(15) = 0 -> tombstone, запоминаем -> 1 занято -> 2 пусто -> используем index 0
        boolean result = ht.insert(15);

        assertTrue(result);
        assertEquals(2, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "INSERT_TOMBSTONE",
            "INSERT_REMEMBER_TOMBSTONE_0",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_2",
            "INSERT_EMPTY_CELL",
            "INSERT_USE_DELETED_SLOT_0",
            "INSERT_SUCCESS"
        ), trace, "Неверная последовательность при встрече tombstone");
    }

    // Использование первого найденного tombstone

    @Test
    void testInsertUsesFirstTombstone() {
        HashTable ht = new HashTable(5);

        ht.insert(0);
        ht.insert(1);
        ht.delete(0);
        ht.delete(1);
        ht.clearTrace();

        // hash(5) = 0 -> tombstone, запоминаем -> 1 tombstone -> 2 пусто -> используем index 0
        boolean result = ht.insert(5);

        assertTrue(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "INSERT_TOMBSTONE",
            "INSERT_REMEMBER_TOMBSTONE_0",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "INSERT_TOMBSTONE",
            "LINEAR_PROBE",
            "PROBE_INDEX_2",
            "INSERT_EMPTY_CELL",
            "INSERT_USE_DELETED_SLOT_0",
            "INSERT_SUCCESS"
        ), trace, "Должен использовать первый найденный tombstone");
    }

    // Дубликат ключа

    @Test
    void testInsertDuplicateKey() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.clearTrace();

        boolean result = ht.insert(10);

        assertFalse(result, "Вставка дубликата должна вернуть false");
        assertEquals(1, ht.size(), "Размер не должен измениться");

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "HASH_COMPUTE",
            "INSERT_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "INSERT_DUPLICATE_KEY"
        ), trace, "Неверная последовательность для дубликата ключа");
    }

    //Вставка в заполненную таблицу

    @Test
    void testInsertFullTable() {
        HashTable ht = new HashTable(3);

        ht.insert(0);
        ht.insert(1);
        ht.insert(2);
        ht.clearTrace();

        boolean result = ht.insert(10);

        assertFalse(result, "Вставка в полную таблицу должна вернуть false");

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "INSERT_START",
            "INSERT_FULL"
        ), trace, "Неверная последовательность для полной таблицы");
    }

    // Поиск - ключ найден сразу

    @Test
    void testSearchKeyFoundImmediately() {
        HashTable ht = new HashTable(5);

        ht.insert(7);
        ht.clearTrace();

        boolean result = ht.search(7);

        assertTrue(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "SEARCH_START",
            "HASH_COMPUTE",
            "SEARCH_INITIAL_INDEX_2",
            "PROBE_INDEX_2",
            "SEARCH_FOUND_KEY"
        ), trace, "Неверная последовательность при поиске найденного ключа");
    }

    // Поиск с линейным пробированием

    @Test
    void testSearchWithProbing() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.insert(5);
        ht.clearTrace();

        boolean result = ht.search(5);

        assertTrue(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "SEARCH_START",
            "HASH_COMPUTE",
            "SEARCH_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "SEARCH_COLLISION",
            "HASH_COMPUTE",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "SEARCH_FOUND_KEY"
        ), trace, "Неверная последовательность при поиске с пробированием");
    }

    // Поиск - ключ не найден (пустая ячейка)

    @Test
    void testSearchNotFoundEmptyCell() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.clearTrace();

        boolean result = ht.search(5);

        assertFalse(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "SEARCH_START",
            "HASH_COMPUTE",
            "SEARCH_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "SEARCH_COLLISION",
            "HASH_COMPUTE",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "SEARCH_EMPTY_CELL",
            "SEARCH_NOT_FOUND"
        ), trace, "Неверная последовательность при поиске несуществующего ключа");
    }

    // Поиск через tombstone

    @Test
    void testSearchThroughTombstone() {
        HashTable ht = new HashTable(5);

        ht.insert(10);
        ht.insert(5);
        ht.delete(10);
        ht.clearTrace();

        boolean result = ht.search(5);

        assertTrue(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "SEARCH_START",
            "HASH_COMPUTE",
            "SEARCH_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "SEARCH_TOMBSTONE",
            "HASH_COMPUTE",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "SEARCH_FOUND_KEY"
        ), trace, "Неверная последовательность при поиске через tombstone");
    }

    // Удаление - ключ найден

    @Test
    void testDeleteKeyFound() {
        HashTable ht = new HashTable(5);

        ht.insert(7);
        ht.clearTrace();

        boolean result = ht.delete(7);

        assertTrue(result);
        assertEquals(0, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "DELETE_START",
            "HASH_COMPUTE",
            "DELETE_INITIAL_INDEX_2",
            "PROBE_INDEX_2",
            "DELETE_FOUND_KEY",
            "DELETE_SUCCESS"
        ), trace, "Неверная последовательность при удалении найденного ключа");
    }

    // Удаление с пробированием

    @Test
    void testDeleteWithProbing() {
        HashTable ht = new HashTable(5);

        ht.insert(10); // index 0
        ht.insert(5);  // index 0 -> 1
        ht.clearTrace();

        boolean result = ht.delete(5);

        assertTrue(result);
        assertEquals(1, ht.size());

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "DELETE_START",
            "HASH_COMPUTE",
            "DELETE_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "DELETE_COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "DELETE_FOUND_KEY",
            "DELETE_SUCCESS"
        ), trace, "Неверная последовательность при удалении с пробированием");
    }

    // Удаление - ключ не найден

    @Test
    void testDeleteKeyNotFound() {
        HashTable ht = new HashTable(5);

        ht.insert(10); // index 0
        ht.clearTrace();

        boolean result = ht.delete(5);

        assertFalse(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "DELETE_START",
            "HASH_COMPUTE",
            "DELETE_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "DELETE_COLLISION",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "DELETE_EMPTY_CELL",
            "DELETE_NOT_FOUND"
        ), trace, "Неверная последовательность при удалении несуществующего ключа");
    }

    // Удаление через tombstone

    @Test
    void testDeleteThroughTombstone() {
        HashTable ht = new HashTable(5);

        ht.insert(15);
        ht.insert(10);
        ht.delete(15);
        ht.clearTrace();

        boolean result = ht.delete(10);

        assertTrue(result);

        List<String> trace = ht.getTracePoints();

        assertEquals(List.of(
            "DELETE_START",
            "HASH_COMPUTE",
            "DELETE_INITIAL_INDEX_0",
            "PROBE_INDEX_0",
            "DELETE_TOMBSTONE",
            "LINEAR_PROBE",
            "PROBE_INDEX_1",
            "DELETE_FOUND_KEY",
            "DELETE_SUCCESS"
        ), trace, "Неверная последовательность при удалении через tombstone");
    }

    // Проверка состояния таблицы

    @Test
    void testTableState() {
        HashTable ht = new HashTable(5);

        ht.insert(12);
        ht.insert(7);

        assertEquals(2, ht.size());
        assertEquals(12, ht.get(2));
        assertEquals(7, ht.get(3));
    }

    // Отрицательные ключи

    @Test
    void testNegativeKeys() {
        HashTable ht = new HashTable(5);

        // hash(-5) = 0
        assertTrue(ht.insert(-5));
        assertEquals(1, ht.size());
        assertEquals(-5, ht.get(0));

        // hash(-10) = 0 -> коллизия -> 1
        assertTrue(ht.insert(-10));
        assertEquals(2, ht.size());
        assertEquals(-5, ht.get(0));
        assertEquals(-10, ht.get(1));
    }
}
