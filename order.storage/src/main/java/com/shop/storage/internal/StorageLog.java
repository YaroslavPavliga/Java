package com.shop.storage.internal;

import java.util.ArrayList;
import java.util.List;

public class StorageLog {
    private final List<String> records = new ArrayList<>();

    public void addRecord(String record) {
        records.add(record);
    }

    public int size() {
        return records.size();
    }
}