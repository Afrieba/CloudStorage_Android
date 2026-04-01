package com.example.cloudstorage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс для управления файлами в облачном хранилище.
 */
public class CloudManager {
    // Тег для фильтрации логов в LogCat
    private static final String TAG = "CloudStorage_Logic";
    private List<CloudFile> storage;

    public CloudManager() {
        this.storage = new ArrayList<CloudFile>();
        Log.d(TAG, "Облачное хранилище инициализировано.");
    }

    /**
     * Метод для загрузки файла в облако.
     */
    public void uploadFile(CloudFile file) {
        Log.i(TAG, "Начало загрузки файла: " + file.getFileName());
        storage.add(file);
        Log.i(TAG, "Файл успешно загружен. Текущее количество файлов: " + storage.size());
    }

    /**
     * Метод для удаления файла из облака.
     */
    public void deleteFile(String fileName) {
        Log.w(TAG, "Запрос на удаление файла: " + fileName);
        // Здесь могла бы быть логика поиска и удаления из списка
        Log.d(TAG, "Файл " + fileName + " удален из облачного списка.");
    }

    /**
     * Метод для получения списка всех файлов.
     */
    public void listFiles() {
        Log.d(TAG, "Запрос списка файлов...");
        for (CloudFile f : storage) {
            Log.v(TAG, "Файл в облаке: " + f.getFileName());
        }
    }
}
