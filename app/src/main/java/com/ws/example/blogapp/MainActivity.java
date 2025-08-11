package com.ws.example.blogapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button loginButton, createBlogButton, blogViewButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Ensure your XML file is named activity_main.xml

        // Initialize buttons
        loginButton = findViewById(R.id.LoginButton);
        createBlogButton = findViewById(R.id.CreateBlogButton);
        blogViewButton = findViewById(R.id.blogView);

        // Set click listeners
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start LoginActivity
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        createBlogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start CreateBlogActivity
                Intent intent = new Intent(MainActivity.this, CreateBlogActivity.class);
                startActivity(intent);
            }
        });

        blogViewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start BlogViewActivity
                Intent intent = new Intent(MainActivity.this, BlogViewActivity.class);
                startActivity(intent);
            }
        });
    }
}
