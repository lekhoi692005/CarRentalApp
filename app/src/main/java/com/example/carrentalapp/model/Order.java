package com.example.carrentalapp.model;

public class Order {
    String hoten, bienso, sodienthoai, ngaydat, ngaylay, ghichu, thanhtoan, tinhtrang;
    int songaythue, dongia, thanhtien;

    public Order(String hoten, String bienso, String sodienthoai, String ngaydat, String ngaylay,
                 int songaythue, int dongia, int thanhtien, String thanhtoan, String tinhtrang, String ghichu) {
        this.hoten = hoten;
        this.bienso = bienso;
        this.sodienthoai = sodienthoai;
        this.ngaydat = ngaydat;
        this.ngaylay = ngaylay;
        this.songaythue = songaythue;
        this.dongia = dongia;
        this.thanhtien = thanhtien;
        this.thanhtoan = thanhtoan;
        this.tinhtrang = tinhtrang;
        this.ghichu = ghichu;
    }

    public Order(String string, String string1, String string2, String string3, String string4,
                 String string5, int anInt, int anInt1, int anInt2,
                 String string6, String string7, String string8) {
    }
}
