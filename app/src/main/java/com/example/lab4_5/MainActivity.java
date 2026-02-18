package com.example.lab4_5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button btnGo;
    ImageButton btnLike, btnDislike;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editText);
        btnGo = findViewById(R.id.btnGo);
        btnLike = findViewById(R.id.btnLike);
        btnDislike = findViewById(R.id.btnDislike);

        btnGo.setOnClickListener(v -> {
            String text = editText.getText().toString();
            Toast.makeText(MainActivity.this,
                    "You entered: " + text,
                    Toast.LENGTH_SHORT).show();
        });

        btnLike.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "You liked the image 👍",
                        Toast.LENGTH_SHORT).show());

        btnDislike.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "You disliked the image 👎",
                        Toast.LENGTH_SHORT).show());
    }
}
