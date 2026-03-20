
package quanlyhocsinh;

import java.util.Date;

public class KhoiTuNhien extends HocSinh{
    float monHoa;

    public KhoiTuNhien() {
    }

    public KhoiTuNhien(float monHoa, String maHS, String hoTen, String lop, Date ngaySinh, boolean gioiTinh, float monVan, float monToan) {
        super(maHS, hoTen, lop, ngaySinh, gioiTinh, monVan, monToan);
        this.monHoa = monHoa;
    }

    public float getMonHoa() {
        return monHoa;
    }

    public void setMonHoa(float monHoa) {
        this.monHoa = monHoa;
    }

    
    @Override
    public float diemTB() {
        return (monVan + monToan + monHoa)/3;
    }

    @Override
    public String toString() {
        return super.toString()+monHoa+" "+diemTB();
    }
    
    
    
    
}
