
package quanlyhocsinh;

import java.util.Date;

public class KhoiXaHoi extends HocSinh{ 
    float monLichSu;

    public KhoiXaHoi() {
    }

    public KhoiXaHoi(float monLichSu, String maHS, String hoTen, String lop, Date ngaySinh, boolean gioiTinh, float monVan, float monToan) {
        super(maHS, hoTen, lop, ngaySinh, gioiTinh, monVan, monToan);
        this.monLichSu = monLichSu;
    }

    public float getMonLichSu() {
        return monLichSu;
    }

    public void setMonLichSu(float monLichSu) {
        this.monLichSu = monLichSu;
    }
    
    
 
    @Override
    public float diemTB() {
        return (monVan + monToan + monLichSu)/3;
    }

    @Override
    public String toString() {
        return super.toString()+monLichSu+" "+diemTB();
    }
    
    
}
