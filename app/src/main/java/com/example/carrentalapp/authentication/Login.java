package com.example.carrentalapp.authentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;
import com.example.carrentalapp.admin.AdminVehicleManagement;
import com.example.carrentalapp.database.DatabaseHelper;
import com.example.carrentalapp.ui.Home;

public class Login extends AppCompatActivity {

    EditText edtPhone, edtPassword;
    Button btnLogin;
    TextView btnRegister;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DatabaseHelper(this);

        edtPhone = findViewById(R.id.user_sodt);
        edtPassword = findViewById(R.id.user_password);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        // mở đăng ký
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, Register.class));
        });


        // đăng nhập
        btnLogin.setOnClickListener(v -> {

            String phone = edtPhone.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();

            if(phone.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.equals("0978") && pass.equals("khoi69"))
            {
                Intent chuyen_admin = new Intent(Login.this, AdminVehicleManagement.class);
                startActivity(chuyen_admin);
                return;
            }


            if(db.checkUser(phone, pass)){
                String name = db.getName(phone, pass);
                Toast.makeText(this, "Xin chào " + name, Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Login.this,Home.class));
            }else{
                Toast.makeText(this, "Sai tài khoản!", Toast.LENGTH_SHORT).show();
            }
        });

    }

}



