
package quanlyhocsinh;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class HocSinh implements IHocSinh{
    String maHS, hoTen, lop;
    Date ngaySinh;
    boolean gioiTinh;
    float monVan, monToan;

    public HocSinh() {
    }

    public HocSinh(String maHS, String hoTen, String lop, Date ngaySinh, boolean gioiTinh, float monVan, float monToan) {
        this.maHS = maHS;
        this.hoTen = hoTen;
        this.lop = lop;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.monVan = monVan;
        this.monToan = monToan;
    }

    public String getMaHS() {
        return maHS;
    }

    public void setMaHS(String maHS) {
        this.maHS = maHS;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public float getMonVan() {
        return monVan;
    }

    public void setMonVan(float monVan) {
        this.monVan = monVan;
    }

    public float getMonToan() {
        return monToan;
    }

    public void setMonToan(float monToan) {
        this.monToan = monToan;
    }

    public String xepLoai(){
    if (diemTB()>=8) {return "Giỏi";}
    if (diemTB()>=7) {return "Khá";}
    if (diemTB()>=5) {return "Trung bình";}
    else {
        return "Yeu";
    }
    }

    

    @Override
    public String toString() {
        return super.toString()+maHS + " " + hoTen + " "+ chuyenNgayThanhChuoi(ngaySinh) + " " +
                chuyenGioiTinhThanhChuoi(gioiTinh) + " " + lop + " " + monVan + " " + monToan;
    }
    public static Date chuyenChuoiThanhNgay(String str){
        try {
            return new SimpleDateFormat("dd/MM/yyyy").parse(str);
        } catch (Exception e) {
        }return null;
    }
    public static  String chuyenNgayThanhChuoi(Date ngay){
        return new SimpleDateFormat("dd/MM/yyyy").format(ngay);
    }
    public static String chuyenGioiTinhThanhChuoi(boolean gt){
        if (gt) {
            return "Nam";
        }
        return "Nữ";
    }
    
     public static boolean chuyenChuoiThanhGioiTinh(String str){
        if(str.equalsIgnoreCase("Nam")){
            return true;
        }
        return false;
    }
    
    
}
    

