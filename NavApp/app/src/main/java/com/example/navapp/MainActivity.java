package com.example.navapp;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим кнопки по ID
        TextView btnStart1 = findViewById(R.id.btnStart1);
        TextView btnStart2 = findViewById(R.id.btnStart2);
        TextView btnStart3 = findViewById(R.id.btnStart3);

        // Устанавливаем обработчики нажатий
        btnStart1.setOnClickListener(v -> startOrder(btnStart1));
        btnStart2.setOnClickListener(v -> startOrder(btnStart2));
        btnStart3.setOnClickListener(v -> startOrder(btnStart3));
    }

    private void startOrder(TextView button) {
        // Меняем цвет фона на зелёный
        button.setBackgroundColor(Color.parseColor("#4CAF50"));

        // Меняем текст
        button.setText("✓ ВЫПОЛНЕНО");

        // Делаем кнопку неактивной (нельзя нажать повторно)
        button.setEnabled(false);
        button.setClickable(false);

        // Убираем эффект нажатия
        button.setForeground(null);
    }
}