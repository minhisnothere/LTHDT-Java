import java.io.*;
import java.util.*;
abstract class HangHoa{
    private String ten, ma;
    protected float GiaNhap, GiaBan;
    protected float Thuong_Ban_Hang = 0.2f;
    protected abstract float LoiNhuan();
  //constructor
    public HangHoa(){
        this.ten = "null";
        this.ma = "null";
        this.GiaBan = 0;
        this.GiaNhap = 0;  
    }
  //constructor
    public HangHoa(String ten, String ma, float GiaBan, float GiaNhap){
        this.ten = ten;
        this.ma = ma;
        this.GiaBan = GiaBan;
        this.GiaNhap = GiaNhap;
    }
  //setter, getter
    public void setTen(String ten){
        this.ten = ten;
    }
    public String getTen(){
        return ten;
    }
    public void setMa(String ma){
        this.ma = ma;
    }
    public String getMa(){
        return ma;
    }
    public void setGiaBan(float GiaBan){
        this.GiaBan = GiaBan;
    }
    public float getGiaBan(){
        return GiaBan;
    }
    public void setGiaNhap(float GiaNhap){
        this.GiaNhap = GiaNhap;
    }
    public float getGiaNhap(){
        return GiaNhap;
    }
  //xuat
    @Override
    public String toString(){
        return ma+"     "+ten+"     "+GiaNhap+"     "+GiaBan+"    ";
    }
}
class DienThoai extends HangHoa{
    private float GiaSimGhep;
  //constructor
    public DienThoai(){
        super();
        GiaSimGhep = 0;
    }
    public DienThoai(String ten, String ma, float GiaBan, float GiaNhap, float GiaSimGhep){
        super(ten, ma, GiaBan, GiaNhap);
        this.GiaSimGhep = GiaSimGhep;
    }
    public void setGiaSimGhep(float GiaSimGhep){
        this.GiaSimGhep = GiaSimGhep;
    }
    public float getGiaSimGhep(){
        return GiaSimGhep;
    }
    @Override
    public float LoiNhuan(){
        return (GiaBan - GiaNhap)*(1-Thuong_Ban_Hang) - GiaSimGhep;
    }
  
    @Override
    public String toString(){
        return super.toString()+GiaSimGhep+"    "+LoiNhuan()+"\n";
    }
}
class MayTinhBang extends HangHoa{
    private float KichThuoc;
    public MayTinhBang(){
        super();
        KichThuoc = 0;
    }
    public MayTinhBang(String ten, String ma, float GiaBan, float GiaNhap, float KichThuoc){
        super(ten,ma,GiaBan,GiaNhap);
        this.KichThuoc = KichThuoc;
    }
    public void setKichThuoc(float KichThuoc){
        this.KichThuoc = KichThuoc;
    }
    public float getKichThuoc(){
        return KichThuoc;
    }
    @Override
    public float LoiNhuan(){
        return (GiaBan - GiaNhap)*(1-Thuong_Ban_Hang);
    }
    @Override
    public String toString(){
        return super.toString()+KichThuoc+"    "+LoiNhuan()+"\n";
    }
}
