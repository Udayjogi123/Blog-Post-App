package com.ws.example.blogapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class CreateBlogActivity extends AppCompatActivity {

    EditText etTitle, etContent, etDescription;
    Button btnSubmit;
    BlogDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_blog_activity);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        etDescription = findViewById(R.id.etDescription);
        btnSubmit = findViewById(R.id.btnSubmit);
        dbHelper = new BlogDatabaseHelper(this);

        btnSubmit.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();
            String description = etDescription.getText().toString().trim();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(content) || TextUtils.isEmpty(description)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = dbHelper.insertBlog(title, content, description);
            if (inserted) {
                Toast.makeText(this, "Blog saved!", Toast.LENGTH_SHORT).show();
                etTitle.setText("");
                etContent.setText("");
                etDescription.setText("");
            } else {
                Toast.makeText(this, "Error saving blog", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
