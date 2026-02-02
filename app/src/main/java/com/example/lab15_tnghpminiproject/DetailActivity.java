package com.example.lab15_tnghpminiproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_detail);

        TextView title = findViewById(R.id.txtTitle);
        TextView body = findViewById(R.id.txtBody);
        Button save = findViewById(R.id.btnSave);

        title.setText(getIntent().getStringExtra("title"));
        body.setText(getIntent().getStringExtra("body"));

        save.setOnClickListener(v ->
                Toast.makeText(this,
                        "Đã lưu tin để đọc offline",
                        Toast.LENGTH_SHORT).show()
        );
    }
}
