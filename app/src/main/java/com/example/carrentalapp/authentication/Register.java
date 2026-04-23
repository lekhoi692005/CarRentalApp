package com.example.carrentalapp.authentication;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;
import com.example.carrentalapp.database.DatabaseHelper;

public class Register extends AppCompatActivity {

    EditText edtName, edtPhone, edtPassword, edtConfirm;
    Button btnRegister;
    DatabaseHelper db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirm = findViewById(R.id.edtConfirm);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();
            String confirm = edtConfirm.getText().toString().trim();

            if(name.isEmpty() || phone.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!pass.equals(confirm)){
                Toast.makeText(this, "Mật khẩu không khớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean insert = db.insertUser(name, phone, pass);

            if(insert){
                Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                finish();
            }else{
                Toast.makeText(this, "Lỗi đăng ký!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

