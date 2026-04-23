package com.example.carrentalapp.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SearchRecentSuggestionsProvider;
import android.icu.util.Calendar;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.carrentalapp.R;
import com.example.carrentalapp.database.DatabaseHelper;

public class CustomerInfo extends AppCompatActivity {

    ImageView imgXe;
    TextView txtTenXe, txtBienSo, txtGia, txtNgayDat, txtTongTien;

    EditText edtHoTen, edtSDT, edtNgayLay, edtSoNgay, edtThanhToan, edtGhiChu;
    Button btnThue, btnBack;

    DatabaseHelper db;
    int songaythue = 0;






    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_info);

        imgXe = findViewById(R.id.imgXe);
        txtTenXe = findViewById(R.id.txtTenXe);
        txtBienSo = findViewById(R.id.txtBienSo);
        txtGia = findViewById(R.id.txtGia);
        txtNgayDat = findViewById(R.id.txtNgayDat);
        txtTongTien = findViewById(R.id.txtTongTien);

        edtHoTen = findViewById(R.id.edtHoTen);
        edtSDT = findViewById(R.id.edtSDT);
        edtNgayLay = findViewById(R.id.edtNgayLay);
        edtSoNgay = findViewById(R.id.edtSoNgay);
        edtThanhToan = findViewById(R.id.edtThanhToan);
        edtGhiChu = findViewById(R.id.edtGhiChu);

        btnThue = findViewById(R.id.btnThue);
        btnBack = findViewById(R.id.btnBack);



        Intent intent = getIntent();
        String anhxe = intent.getStringExtra("anhxe");
        String tenxe = intent.getStringExtra("tenxe");
        String bienso = intent.getStringExtra("bienso");
        int gia = intent.getIntExtra("gia",0);

        //hien thi
        txtTenXe.setText("Tên xe: "+ tenxe);
        txtGia.setText("Gía: "+gia +"VND");
        txtBienSo.setText("Biến số: "+bienso);
        if (anhxe != null){
            imgXe.setImageURI(Uri.parse(anhxe));
        }


        // lay ngày hôm nay
        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);


        String ngaydat = day + "/"+ month+"/" +year;







        txtNgayDat.setText("Ngày dặt: "+ngaydat);

        edtSoNgay.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().isEmpty()) {
                    int so = Integer.parseInt(s.toString());
                    txtTongTien.setText("Tổng tiền: " + (so * gia) + " VND");
                }
            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }
        });

        int thanhtien = (songaythue * gia);



        btnThue.setOnClickListener(view -> {

            String hoten = edtHoTen.getText().toString();
            String sdt = edtSDT.getText().toString();
            String ngaylay = edtNgayLay.getText().toString();
            String ghichu = edtGhiChu.getText().toString();

            if (edtSoNgay.getText().toString().isEmpty()) {
                Toast.makeText(this, "Nhập số ngày", Toast.LENGTH_SHORT).show();
                return;
            }

            db = new DatabaseHelper(this);
            String madon = db.taomadon();
            boolean donthue = db.inserdatxe(
                    madon,
                    bienso,
                    hoten,
                    sdt,
                    ngaydat,
                    ngaylay,
                    songaythue,
                    gia,
                    thanhtien,
                    "Chua thanh toan",
                    "Chưa phê duyệt",
                    ghichu

            );

            if (donthue){
                Toast.makeText(this, "Thành công", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Lỗi", Toast.LENGTH_SHORT).show();
            }


        });

        btnBack.setOnClickListener(view -> {
            Intent intent1 = new Intent(CustomerInfo.this,Home.class);
            startActivity(intent1);
        });







    }
}