package com.example.carrentalapp.adapter;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.model.Vehicle;
import com.example.carrentalapp.ui.CustomerInfo;

import java.util.List;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.XeViewHolder>{

    List<Vehicle> list;
    public VehicleAdapter (List<Vehicle> list){
        this.list =list;
    }

    @NonNull
    @Override
    public VehicleAdapter.XeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_admin_item_vehicle,parent,false);
        return new XeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehicleAdapter.XeViewHolder holder, int position) {
        Vehicle xe = list.get(position);
        holder.img1.setImageURI(Uri.parse(xe.getHinh1()));
        holder.img2.setImageURI(Uri.parse(xe.getHinh2()));
        holder.txtTen.setText(xe.getTen());
        holder.txtGia.setText(String.valueOf(xe.getGia()));
        holder.txtBienSo.setText(xe.getBienso());
        holder.txtThongtin.setText(xe.getMota());

        // xu ly button mua va xem the,

        holder.thue.setOnClickListener(v ->{
            Intent intent = new Intent(holder.itemView.getContext(), CustomerInfo.class);
            intent.putExtra("anhxe",xe.getHinh1());
            intent.putExtra("tenxe",xe.getTen());
            intent.putExtra("gia",xe.getGia());
            intent.putExtra("bienso",xe.getBienso());

            holder.itemView.getContext().startActivity(intent);

        });




    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class XeViewHolder extends RecyclerView.ViewHolder {
        ImageView img1,img2;
        TextView txtTen,txtGia,txtBienSo,txtThongtin;
        Button thue,xemthem;

        //


        public XeViewHolder(@NonNull View itemView) {
            super(itemView);
            img1 = itemView.findViewById(R.id.imgxe1);
            img2 = itemView.findViewById(R.id.imgxe2);
            txtTen = itemView.findViewById(R.id.txtTenXe);
            txtGia = itemView.findViewById(R.id.txtGia);
            txtBienSo = itemView.findViewById(R.id.txtBienSo);
            txtThongtin = itemView.findViewById(R.id.txtThongTin);
            thue = itemView.findViewById(R.id.btnThue);
            xemthem = itemView.findViewById(R.id.btnXemThem);

        }
    }
}
