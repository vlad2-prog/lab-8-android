package com.example.lab8;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mainLayout = findViewById(R.id.main);
    }

    public void onCloseButtonClick(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Выход")
                .setMessage("Закрыть приложение?")
                .setPositiveButton("Да", (dialog, id) -> finish())
                .setNegativeButton("Нет", null)
                .show();
    }

    public void onChoiceButtonClick(View view) {
        String[] ingredients = {"Хлеб", "Сыр", "Ветчина", "Салат", "Помидор", "Огурец"};
        boolean[] selected = new boolean[ingredients.length];

        new AlertDialog.Builder(this)
                .setTitle("Ингредиенты для сэндвича")
                .setMultiChoiceItems(ingredients, selected, null)
                .setPositiveButton("Готово", (dialog, id) -> {
                    StringBuilder result = new StringBuilder("Выбрано: ");
                    for (int i = 0; i < selected.length; i++) {
                        if (selected[i]) result.append(ingredients[i]).append(" ");
                    }
                    Toast.makeText(this, result.toString(), Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    public void onThemeButtonClick(View view) {
        String[] colors = {"Синий", "Зеленый", "Красный", "Стандартный"};
        int[] colorValues = {Color.BLUE, Color.GREEN, Color.RED, Color.LTGRAY};

        new AlertDialog.Builder(this)
                .setTitle("Цвет фона")
                .setItems(colors, (dialog, which) -> {
                    mainLayout.setBackgroundColor(colorValues[which]);
                    Toast.makeText(this, colors[which], Toast.LENGTH_SHORT).show();
                })
                .show();
    }
}