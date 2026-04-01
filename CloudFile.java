package com.example.cloudstorage;

import android.util.Log;

/**
 * Класс модели файла облачного хранилища.
 */
public class CloudFile {
    private String fileName;
    private long fileSize;

    // Конструктор для создания объекта файла
    public CloudFile(String name, long size) {
        this.fileName = name;
        this.fileSize = size;
        Log.d("CloudStorage", "Создан объект файла: " + name);
    }

    // Метод получения имени файла
    public String getFileName() {
        return fileName;
    }
}
