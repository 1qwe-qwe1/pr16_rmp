package com.example.pr16_rmp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText editTextText;
    private TextView textView;
    private Button buttonSave, buttonLoad;
    private SharedPreferences sPref;

    private final String saved_text = "saved_text";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editTextText = findViewById(R.id.editTextText);
        textView = findViewById(R.id.textView);
        buttonSave = findViewById(R.id.buttonSave);
        buttonLoad = findViewById(R.id.buttonLoad);

        buttonSave.setOnClickListener(this);
        buttonLoad.setOnClickListener(this);

        loadText();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.buttonSave) {
            saveText();
        } else if (id == R.id.buttonLoad) {
            loadText();
        }
    }

    private void saveText() {
        try {
            sPref = getPreferences(MODE_PRIVATE);

            SharedPreferences.Editor ed = sPref.edit();

            String textToSave = editTextText.getText().toString();

            if (textToSave.isEmpty()) {
                Toast.makeText(this, "Введите текст для сохранения", Toast.LENGTH_SHORT).show();
                return;
            }

            ed.putString(saved_text, textToSave);
            ed.apply();

            Toast.makeText(this, "Текст сохранен!", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Ошибка при сохранении", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadText() {
        try {
            sPref = getPreferences(MODE_PRIVATE);

            String savedText = sPref.getString(saved_text, "");

            if (savedText.isEmpty()) {
                textView.setText("Нет сохраненного текста");
                Toast.makeText(this, "Сначала сохраните текст", Toast.LENGTH_SHORT).show();
            } else {
                textView.setText(savedText);
                Toast.makeText(this, "Текст загружен!", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Ошибка при загрузке", Toast.LENGTH_SHORT).show();
        }
    }
}
