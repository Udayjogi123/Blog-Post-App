package com.ws.example.blogapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class BlogViewActivity extends AppCompatActivity {

    ListView listView;
    Button homeButton;
    BlogDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.blogview);

        listView = findViewById(R.id.listView);
        homeButton = findViewById(R.id.homeButton);
        dbHelper = new BlogDatabaseHelper(this);

        ArrayList<String> blogs = dbHelper.getAllBlogs();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, blogs);
        listView.setAdapter(adapter);

        homeButton.setOnClickListener(view -> {
            startActivity(new Intent(BlogViewActivity.this, MainActivity.class));
            finish();
        });
    }
}
