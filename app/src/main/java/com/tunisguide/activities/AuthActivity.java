package com.tunisguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.tunisguide.R;
import com.tunisguide.database.DatabaseHelper;
import com.tunisguide.utils.SessionManager;

public class AuthActivity extends AppCompatActivity {

    private TextView tabLogin, tabRegister, tvAuthTitle, tvAuthSubtitle;
    private LinearLayout layoutNameField, layoutConfirmPassword;
    private TextInputEditText etName, etEmail, etPassword, etConfirmPassword;
    private MaterialButton btnSubmitAuth, btnFillMainAccount;
    private MaterialCardView cardMainAccountDemo;

    private boolean isRegisterMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (SessionManager.isLoggedIn(this)) {
            navigateToMain();
            return;
        }

        setContentView(R.layout.activity_auth);
        initViews();
        setupListeners();
    }

    private void initViews() {
        tabLogin = findViewById(R.id.tabLogin);
        tabRegister = findViewById(R.id.tabRegister);
        tvAuthTitle = findViewById(R.id.tvAuthTitle);
        tvAuthSubtitle = findViewById(R.id.tvAuthSubtitle);

        layoutNameField = findViewById(R.id.layoutNameField);
        layoutConfirmPassword = findViewById(R.id.layoutConfirmPassword);

        etName = findViewById(R.id.etAuthName);
        etEmail = findViewById(R.id.etAuthEmail);
        etPassword = findViewById(R.id.etAuthPassword);
        etConfirmPassword = findViewById(R.id.etAuthConfirmPassword);

        btnSubmitAuth = findViewById(R.id.btnSubmitAuth);
        btnFillMainAccount = findViewById(R.id.btnFillMainAccount);
        cardMainAccountDemo = findViewById(R.id.cardMainAccountDemo);
    }

    private void setupListeners() {
        tabLogin.setOnClickListener(v -> switchMode(false));
        tabRegister.setOnClickListener(v -> switchMode(true));

        btnFillMainAccount.setOnClickListener(v -> {
            etEmail.setText(SessionManager.MAIN_ACCOUNT_EMAIL);
            etPassword.setText(SessionManager.MAIN_ACCOUNT_PASS);
            etEmail.setError(null);
            etPassword.setError(null);
        });

        btnSubmitAuth.setOnClickListener(v -> {
            if (isRegisterMode) {
                attemptRegister();
            } else {
                attemptLogin();
            }
        });
    }

    private void switchMode(boolean register) {
        isRegisterMode = register;
        if (register) {
            tabRegister.setBackgroundResource(R.drawable.bg_chip_selected);
            tabRegister.setTextColor(getResources().getColor(R.color.surface_white));
            tabLogin.setBackground(null);
            tabLogin.setTextColor(getResources().getColor(R.color.text_secondary));

            tvAuthTitle.setText(R.string.auth_create_account);
            tvAuthSubtitle.setText(R.string.auth_register_subtitle);
            layoutNameField.setVisibility(View.VISIBLE);
            layoutConfirmPassword.setVisibility(View.VISIBLE);
            btnSubmitAuth.setText(R.string.auth_btn_register);
            cardMainAccountDemo.setVisibility(View.GONE);
        } else {
            tabLogin.setBackgroundResource(R.drawable.bg_chip_selected);
            tabLogin.setTextColor(getResources().getColor(R.color.surface_white));
            tabRegister.setBackground(null);
            tabRegister.setTextColor(getResources().getColor(R.color.text_secondary));

            tvAuthTitle.setText(R.string.auth_welcome_back);
            tvAuthSubtitle.setText(R.string.auth_login_subtitle);
            layoutNameField.setVisibility(View.GONE);
            layoutConfirmPassword.setVisibility(View.GONE);
            btnSubmitAuth.setText(R.string.auth_btn_login);
            cardMainAccountDemo.setVisibility(View.VISIBLE);
        }
    }

    private void attemptLogin() {
        String email = getTextValue(etEmail);
        String password = getTextValue(etPassword);

        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email address");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Please enter your password");
            etPassword.requestFocus();
            return;
        }

        DatabaseHelper db = DatabaseHelper.getInstance(this);
        String[] user = db.authenticateUser(email, password);
        if (user != null) {
            SessionManager.createSession(this, user[0], user[1], user[2]);
            Toast.makeText(this, "Welcome, " + user[0] + "!", Toast.LENGTH_SHORT).show();
            navigateToMain();
        } else {
            Toast.makeText(this, "Invalid email or password. Try the Main Account or Register.", Toast.LENGTH_LONG).show();
        }
    }

    private void attemptRegister() {
        String name = getTextValue(etName);
        String email = getTextValue(etEmail);
        String password = getTextValue(etPassword);
        String confirm = getTextValue(etConfirmPassword);

        if (TextUtils.isEmpty(name) || name.length() < 2) {
            etName.setError("Please enter your full name");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email address");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 4) {
            etPassword.setError("Password must be at least 4 characters");
            etPassword.requestFocus();
            return;
        }
        if (!password.equals(confirm)) {
            etConfirmPassword.setError("Passwords do not match");
            etConfirmPassword.requestFocus();
            return;
        }

        DatabaseHelper db = DatabaseHelper.getInstance(this);
        if (db.isEmailRegistered(email)) {
            etEmail.setError("This email is already registered");
            etEmail.requestFocus();
            return;
        }

        boolean created = db.registerUser(name, email, password);
        if (created) {
            SessionManager.createSession(this, name, email, "Explorer");
            Toast.makeText(this, "Account created! Welcome, " + name, Toast.LENGTH_SHORT).show();
            navigateToMain();
        } else {
            Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    private String getTextValue(TextInputEditText field) {
        return field.getText() == null ? "" : field.getText().toString().trim();
    }

    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
