package com.example.cloudstorage;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
	    super.onCreate(savedInstanceState);
	    setContentView(R.layout.activity_main);

	    // 1. Инициализация менеджеров облачного хранилища
	    UserManager userManager = new UserManager();
	    CloudManager cloudManager = new CloudManager();

	    // 2. Попытка входа в систему (Авторизация)
	    // Мы передаем логин "admin" и пароль "1234", чтобы логин прошел успешно
	    if (userManager.login("admin", "1234")) {
	        
	        // 3. Создание объекта файла для загрузки
	        // Например, фото из отпуска размером 5 мегабайт
	        CloudFile myPhoto = new CloudFile("vacation_photo.png", 5120);
	        
	        // 4. Загрузка файла в облако
	        cloudManager.uploadFile(myPhoto);
	        
	        // 5. Проверка списка файлов в облаке
	        cloudManager.listFiles();
	        
	        // 6. Удаление файла (имитация очистки места)
	        cloudManager.deleteFile("old_backup.zip");

	        // 7. Выход из системы
	        userManager.logout();
	    } else {
	        // Если логин не прошел, выводим ошибку в лог
	        android.util.Log.e("CloudStorage_Main", "Доступ к облаку запрещен!");
	    }
	}


	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		// Handle action bar item clicks here. The action bar will
		// automatically handle clicks on the Home/Up button, so long
		// as you specify a parent activity in AndroidManifest.xml.
		int id = item.getItemId();
		if (id == R.id.action_settings) {
			return true;
		}
		return super.onOptionsItemSelected(item);
	}
}
