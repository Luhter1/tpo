package org.tpo.hashtable;

import java.util.ArrayList;
import java.util.List;

public class HashTable {

    public static final int DELETED = Integer.MIN_VALUE;
    private final int[] table;
    private final int capacity;
    private int size;

    private List<String> tracePoints;

    public HashTable(int capacity) {
        this.capacity = capacity;
        this.table = new int[capacity];
        this.size = 0;
        this.tracePoints = new ArrayList<>();

        for (int i = 0; i < capacity; i++) {
            table[i] = Integer.MAX_VALUE;
        }
    }

    private int hash(int key) {
        recordTrace("HASH_COMPUTE");
        return Math.abs(key) % capacity;
    }

    public boolean insert(int key) {
        if (key == Integer.MAX_VALUE || key == DELETED) {
            throw new IllegalArgumentException("Reserved key value");
        }

        recordTrace("INSERT_START");

        if (size >= capacity) {
            recordTrace("INSERT_FULL");
            return false;
        }

        int index = hash(key);
        int firstDeleted = -1;
        int probeCount = 0;
        recordTrace("INSERT_INITIAL_INDEX_" + index);

        while (probeCount < capacity) {
            recordTrace("PROBE_INDEX_" + index);

            if (table[index] == Integer.MAX_VALUE) {
                recordTrace("INSERT_EMPTY_CELL");

                if (firstDeleted != -1) {
                    index = firstDeleted;
                    recordTrace("INSERT_USE_DELETED_SLOT_" + index);
                }

                table[index] = key;
                size++;
                recordTrace("INSERT_SUCCESS");

                return true;
            } else if (table[index] == DELETED) {
                recordTrace("INSERT_TOMBSTONE");

                if (firstDeleted == -1) {
                    firstDeleted = index;
                    recordTrace("INSERT_REMEMBER_TOMBSTONE_" + index);
                }
            } else if (table[index] == key) {
                recordTrace("INSERT_DUPLICATE_KEY");
                return false;
            } else {
                recordTrace("COLLISION");
            }

            index = (index + 1) % capacity;
            probeCount++;
            recordTrace("LINEAR_PROBE");
        }

        recordTrace("INSERT_FAILED_NO_SLOT");
        return false;
    }

    public boolean search(int key) {
        recordTrace("SEARCH_START");

        int index = hash(key);
        int probeCount = 0;
        recordTrace("SEARCH_INITIAL_INDEX_" + index);

        while (probeCount < capacity) {
            recordTrace("PROBE_INDEX_" + index);

            if (table[index] == Integer.MAX_VALUE) {
                recordTrace("SEARCH_EMPTY_CELL");
                recordTrace("SEARCH_NOT_FOUND");
                return false;
            } else if (table[index] == key) {
                recordTrace("SEARCH_FOUND_KEY");
                return true;
            } else if (table[index] == DELETED) {
                recordTrace("SEARCH_TOMBSTONE");
            } else {
                recordTrace("SEARCH_COLLISION");
            }

            index = (index + 1) % capacity;
            probeCount++;

            if (index == hash(key)) {
                recordTrace("SEARCH_LOOP_COMPLETE");
            }

            recordTrace("LINEAR_PROBE");
        }

        recordTrace("SEARCH_NOT_FOUND");
        return false;
    }

    public boolean delete(int key) {
        recordTrace("DELETE_START");

        int index = hash(key);
        int probeCount = 0;
        recordTrace("DELETE_INITIAL_INDEX_" + index);

        while (probeCount < capacity) {
            recordTrace("PROBE_INDEX_" + index);

            if (table[index] == Integer.MAX_VALUE) {
                recordTrace("DELETE_EMPTY_CELL");
                recordTrace("DELETE_NOT_FOUND");
                return false;
            } else if (table[index] == key) {
                recordTrace("DELETE_FOUND_KEY");
                table[index] = DELETED;
                size--;
                recordTrace("DELETE_SUCCESS");
                return true;
            } else if (table[index] == DELETED) {
                recordTrace("DELETE_TOMBSTONE");
            } else {
                recordTrace("DELETE_COLLISION");
            }

            index = (index + 1) % capacity;
            probeCount++;
            recordTrace("LINEAR_PROBE");
        }

        recordTrace("DELETE_NOT_FOUND");
        return false;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public int get(int index) {
        return table[index];
    }

    private void recordTrace(String point) {
        tracePoints.add(point);
    }

    public List<String> getTracePoints() {
        return new ArrayList<>(tracePoints);
    }

    public void clearTrace() {
        tracePoints.clear();
    }
}
