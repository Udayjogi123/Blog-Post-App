package com.ws.example.blogapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText usernameInput, passwordInput;
    Button loginButton, googleLogin, facebookLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);
        googleLogin = findViewById(R.id.googleLogin);
        facebookLogin = findViewById(R.id.facebookLogin);

        loginButton.setOnClickListener(view -> {
            String user = usernameInput.getText().toString();
            String pass = passwordInput.getText().toString();

            if (user.equals("admin") && pass.equals("1234")) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        googleLogin.setOnClickListener(v ->
                Toast.makeText(this, "Google Login Clicked", Toast.LENGTH_SHORT).show());

        facebookLogin.setOnClickListener(v ->
                Toast.makeText(this, "Facebook Login Clicked", Toast.LENGTH_SHORT).show());
    }
}
