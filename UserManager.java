package com.example.cloudstorage;

import android.util.Log;

/**
 * Класс для управления пользователями облачного хранилища.
 */
public class UserManager {
    // Тег для фильтрации логов в LogCat
    private static final String TAG = "CloudStorage_User";
    private String currentUserName;

    public UserManager() {
        Log.d(TAG, "Менеджер пользователей запущен.");
    }

    /**
     * Метод для авторизации пользователя в системе.
     */
    public boolean login(String username, String password) {
        Log.i(TAG, "Попытка входа пользователя: " + username);
        
        // Простая проверка (в реальности здесь был бы запрос к серверу)
        if (username.equals("admin") && password.equals("1234")) {
            this.currentUserName = username;
            Log.i(TAG, "Пользователь успешно авторизован: " + username);
            return true;
        } else {
            Log.e(TAG, "Ошибка авторизации: неверный логин или пароль для " + username);
            return false;
        }
    }

    /**
     * Метод для выхода из учетной записи.
     */
    public void logout() {
        Log.w(TAG, "Пользователь " + currentUserName + " вышел из системы.");
        this.currentUserName = null;
    }

    /**
     * Получение имени текущего пользователя.
     */
    public String getCurrentUser() {
        Log.v(TAG, "Запрос текущего пользователя: " + currentUserName);
        return currentUserName;
    }
}
