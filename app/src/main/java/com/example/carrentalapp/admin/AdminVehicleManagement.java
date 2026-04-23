package com.example.carrentalapp.admin;



import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.adapter.AdminVehicleAdapter;
import com.example.carrentalapp.authentication.Login;
import com.example.carrentalapp.database.DatabaseHelper;
import com.example.carrentalapp.model.Vehicle;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class AdminVehicleManagement extends AppCompatActivity {

    EditText edittenxe,editbienso,editdongia,editmota;
    Button chonanh1,chonanh2,them,xoa,sua,chuyen;
    ImageView anh1,anh2;
    TextView btnql;
    Uri uri1,uri2; // duong dan anh
    DatabaseHelper db;
    List<Vehicle> list;
    int selectposition = -1;
    RecyclerView recyclerView;
    AdminVehicleAdapter adapter;


    private String saveImage(Uri uri) {
        try {
            InputStream is = getContentResolver().openInputStream(uri);
            if (is == null) return null;

            File file = new File(getFilesDir(), System.currentTimeMillis() + ".jpg");
            OutputStream os = new FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int length;

            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }

            os.close();
            is.close();

            return file.getAbsolutePath();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle save){
        super.onCreate(save);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_vehicle_management);

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{
                    android.Manifest.permission.READ_MEDIA_IMAGES
            }, 1);
        }

        // anh xa
        edittenxe = (EditText) findViewById(R.id.edittenxe);
        editbienso = (EditText) findViewById(R.id.editbienso);
        editdongia = (EditText) findViewById(R.id.editdongia);
        editmota = (EditText) findViewById(R.id.editmota);

        chonanh1 = (Button) findViewById(R.id.btnChonAnh1);
        chonanh2 = (Button) findViewById(R.id.btnChonAnh2);
        anh1 = (ImageView) findViewById(R.id.img1);
        anh2 = (ImageView) findViewById(R.id.img2);

        them = (Button) findViewById(R.id.btnthem);
        xoa = (Button) findViewById(R.id.btnxoa);
        sua = (Button) findViewById(R.id.btnsua);
        chuyen = (Button) findViewById(R.id.btnchuyen);

        btnql = (TextView) findViewById(R.id.btnquaylaidangnhap) ;

        recyclerView = findViewById(R.id.recyclereditxe);

        db = new DatabaseHelper(this);

        list = db.laythongtinxe();

        adapter = new AdminVehicleAdapter(list, position -> {
            selectposition = position;
            Toast.makeText(AdminVehicleManagement.this,"Da chon item "+selectposition,Toast.LENGTH_SHORT).show();


        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);









        //viet ham chon anh1

        ActivityResultLauncher<Intent> pickImage1 = registerForActivityResult(new
                ActivityResultContracts.StartActivityForResult(),result ->{
            if (result.getResultCode() == RESULT_OK && result.getData() != null
                    && result.getData().getData() != null)
            {
                uri1 = result.getData().getData();
                anh1.setImageURI(uri1);
            }
        } );

        //viet ham chon anh2
        ActivityResultLauncher<Intent> pickImage2 = registerForActivityResult(new
                        ActivityResultContracts.StartActivityForResult(), result ->{
                    if (result.getResultCode() == RESULT_OK && result.getData() !=null
                            && result.getData().getData() != null)
                    {
                        uri2 = result.getData().getData();
                        anh2.setImageURI(uri2);
                    }

                }
        );

        chonanh1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i1 = new Intent(Intent.ACTION_PICK);
                i1.setType("image/*");
                pickImage1.launch(i1);
            }
        });

        chonanh2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i2 = new Intent(Intent.ACTION_PICK);
                i2.setType("image/*");
                pickImage2.launch(i2);
            }
        });

        //Viet ham them xe
        them.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tenxe = edittenxe.getText().toString().trim();
                String bienso = editbienso.getText().toString().trim();
                int dongia = Integer.parseInt(editdongia.getText().toString());
                String mota = editmota.getText().toString().trim();



                if (tenxe.isEmpty() || bienso.isEmpty() || dongia<0 || mota.isEmpty()
                        || uri1 == null || uri2 ==null)
                {
                    Toast.makeText(AdminVehicleManagement.this,"Nhap day du!",Toast.LENGTH_SHORT).show();
                    return;
                }
                else {
                    String path1 = saveImage(uri1);
                    String path2 = saveImage(uri2);

                    boolean insert = db.inserdatabasexe(
                            path1,
                            path2,
                            tenxe,
                            bienso,
                            dongia,
                            mota
                    );

                    if (insert){
                        Toast.makeText(AdminVehicleManagement.this,"Them xe thanh cong ",Toast.LENGTH_SHORT).show();
                        list.clear();
                        list.addAll(db.laythongtinxe());
                        adapter.notifyDataSetChanged();
                    }
                    else{
                        Toast.makeText(AdminVehicleManagement.this,"Them xe that bai ",Toast.LENGTH_SHORT).show();
                    }

                }


            }
        });

        //xoa
        xoa.setOnClickListener(view -> {

            if(selectposition ==-1)
            {
                Toast.makeText(AdminVehicleManagement.this,"Nhap xe truoc",Toast.LENGTH_SHORT).show();
                return;
            }

            Vehicle xe = list.get(selectposition);
            boolean delete = db.xoathongtinxe(xe.getStt());
            if (delete)
            {
                list.remove(selectposition);
                adapter.notifyDataSetChanged();
                Toast.makeText(AdminVehicleManagement.this, "Xóa thành công", Toast.LENGTH_SHORT).show();
                selectposition = -1;
            }
            else {
                Toast.makeText(AdminVehicleManagement.this, "Xóa thất bại", Toast.LENGTH_SHORT).show();
                return;
            }


        });


        //cap nhap

        sua.setOnClickListener(view -> {
            if (selectposition==-1)
            {
                Toast.makeText(AdminVehicleManagement.this,"Nhap xe truoc",Toast.LENGTH_SHORT).show();
                return;
            }

            String tenxe = edittenxe.getText().toString().trim();
            String bienso = editbienso.getText().toString().trim();
            String dongiastr = editdongia.getText().toString().trim();
            String mota = editmota.getText().toString().trim();

            if (tenxe.isEmpty()||bienso.isEmpty()||dongiastr.isEmpty()||mota.isEmpty() )
            {
                Toast.makeText(AdminVehicleManagement.this,"vui long nhap day du thong tin",Toast.LENGTH_SHORT).show();
                return;
            }
            int dongia = Integer.parseInt(dongiastr);
            Vehicle xe = list.get(selectposition);


            String hinh1 = (uri1 != null) ? saveImage(uri1) : xe.getHinh1();
            String hinh2 = (uri2 != null) ? saveImage(uri2) : xe.getHinh2();


            boolean update = db.suathongtinxe(
                    xe.getStt(),
                    hinh1,
                    hinh2,
                    tenxe,
                    bienso,
                    dongia,
                    mota
            );
            if (update)
            {
                Toast.makeText(AdminVehicleManagement.this,"Cap nhap thanh cong",Toast.LENGTH_SHORT).show();
                //cap nhap lai list

                list.set(selectposition, new Vehicle(
                        xe.getStt(),
                        hinh1,
                        hinh2,
                        tenxe,
                        bienso,
                        dongia,
                        mota
                ));
                adapter.notifyDataSetChanged();
                selectposition =-1;
            }
            else {
                Toast.makeText(AdminVehicleManagement.this, "Sửa thất bại", Toast.LENGTH_SHORT).show();
                return;
            }
        });


        btnql.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent quaylaidangnhap = new Intent(AdminVehicleManagement.this, Login.class);
                startActivity(quaylaidangnhap);
                return;
            }
        });
    }
}