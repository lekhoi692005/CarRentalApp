package com.example.carrentalapp.ui;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.adapter.VehicleAdapter;
import com.example.carrentalapp.database.DatabaseHelper;
import com.example.carrentalapp.model.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity{
    List<Vehicle> list;
    RecyclerView recyclerView;
    VehicleAdapter adapter;
    ImageView bamtimkiem;
    EditText timkiem;
    ImageView btnhome, btncart, btnmenu;

    DatabaseHelper db;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bamtimkiem = (ImageView) findViewById(R.id.nuttimkiem);
        timkiem = (EditText) findViewById(R.id.edtSearch);
        btnhome = (ImageView) findViewById(R.id.btnHome);
        btncart = (ImageView) findViewById(R.id.btnCart);
        btnmenu = (ImageView) findViewById(R.id.btnMenu);


        recyclerView = findViewById(R.id.recyclerViewXe);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // tao mau du lieu

        db = new DatabaseHelper(this);
        list = db.laythongtinxe();

        if (list == null) {
            list = new ArrayList<>();
        }

        adapter = new VehicleAdapter(list);
        recyclerView.setAdapter(adapter);




        bamtimkiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String timkiemxe = timkiem.getText().toString();
                if (timkiemxe.isEmpty())
                {
                    adapter = new VehicleAdapter(list);
                    recyclerView.setAdapter(adapter);
                }
                else {
                    ArrayList<Vehicle> kq_timkiem = new ArrayList<>();
                    for (Vehicle xe : list)
                    {
                        if(xe.getTen().toLowerCase().contains(timkiemxe.toLowerCase()))
                        {
                            kq_timkiem.add(xe);
                        }
                    }
                    adapter = new VehicleAdapter(kq_timkiem);
                    recyclerView.setAdapter(adapter);
                }


            }
        });

        btncart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent chuyensangcart = new Intent(Home.this,Cart.class);
                startActivity(chuyensangcart);
                return;
            }
        });


    }
}