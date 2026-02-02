package com.example.lab15_tnghpminiproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab15_tnghpminiproject.adapter.NewsAdapter;
import com.example.lab15_tnghpminiproject.model.News;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    NewsAdapter adapter;
    List<News> newsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ✅ TẠO DỮ LIỆU TIẾNG VIỆT (KHÔNG DÙNG API ENGLISH)
        newsList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            newsList.add(new News(i));
        }

        adapter = new NewsAdapter(this, newsList);
        recyclerView.setAdapter(adapter);
    }
}
