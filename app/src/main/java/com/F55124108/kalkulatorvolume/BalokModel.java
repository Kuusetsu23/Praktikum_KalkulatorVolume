package com.F55124108.kalkulatorvolume;

public class BalokModel {
    private double panjang;
    private double lebar;
    private double tinggi;

    public BalokModel() {
    }

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }

    public double hitungPenjumlahan() {
        return panjang + lebar + tinggi;
    }

    public double hitungPengurangan() {
        return panjang - lebar - tinggi;
    }

    public double hitungPembagian() {
        return panjang / lebar / tinggi;
    }
}