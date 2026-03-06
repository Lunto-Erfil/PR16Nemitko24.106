package com.example.pr16nemitkopr24106;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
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

    private static final String TAG = "MainActivity";
    private static final String SAVED_TEXT = "saved_text";

    private EditText etText;
    private TextView tvOut;
    private Button btnSave;
    private Button btnLoad;

    private SharedPreferences sPref;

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

        etText = findViewById(R.id.etText);
        tvOut = findViewById(R.id.tvOut);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);

        btnSave.setOnClickListener(this);
        btnLoad.setOnClickListener(this);

        loadText();
    }

    private void saveText() {
        sPref = getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor ed = sPref.edit();
        ed.putString(SAVED_TEXT, etText.getText().toString());
        ed.apply();
        Toast.makeText(this, "Text saved", Toast.LENGTH_SHORT).show();
    }

    private void loadText() {
        sPref = getPreferences(MODE_PRIVATE);
        String savedText = sPref.getString(SAVED_TEXT, "");
        etText.setText(savedText);
        tvOut.setText(savedText.isEmpty() ? "Текст ещё не сохранён" : savedText);
        Toast.makeText(this, "Текст загружен", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onClick(View v) {
        Log.d(TAG, "Определяем нажатую кнопку по id");
        int id = v.getId();
        if (id == R.id.btnSave) {
            Log.d(TAG, "Нажата кнопка Save");
            tvOut.setText("Нажата кнопка Save");
            Toast.makeText(this, "Нажата кнопка Save", Toast.LENGTH_LONG).show();
            saveText();
        } else if (id == R.id.btnLoad) {
            Log.d(TAG, "Нажата кнопка Load");
            tvOut.setText("Нажата кнопка Load");
            Toast.makeText(this, "Нажата кнопка Load", Toast.LENGTH_LONG).show();
            loadText();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        saveText();
    }
}