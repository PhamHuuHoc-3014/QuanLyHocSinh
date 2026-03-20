
package quanlyhocsinh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;

public class DanhSachHocSinh {
     ArrayList<HocSinh> arr=new ArrayList<>();
     
public void themVao(HocSinh hs){
        arr.add(hs);
    }

public void docFile(String tenFile){
    try {
        FileReader fr=new FileReader(tenFile);
        BufferedReader br=new BufferedReader(fr);
        String line="";
        while (true) {            
            line=br.readLine();
            if (line==null) {
                break;
            }
            String s[]=line.split(",");
            String maHS = s[1];
            String hoTen = s[2];
            Date ngaySinh = HocSinh.chuyenChuoiThanhNgay(s[3]);
            boolean gioiTinh = HocSinh.chuyenChuoiThanhGioiTinh(s[4]);
            String lop = s[5];
            float monVan = Float.parseFloat(s[6]);
            float monToan = Float.parseFloat(s[7]);
            if (s[0].equalsIgnoreCase("1")) {
                float monLichSu = Float.parseFloat(s[8]);
                KhoiXaHoi kxh=new KhoiXaHoi(monLichSu, maHS, hoTen, lop, ngaySinh, gioiTinh, monVan, monToan);
                themVao(kxh);
            } else {
                float monHoa = Float.parseFloat(s[9]);
                KhoiTuNhien ktn=new KhoiTuNhien(monHoa, maHS, hoTen, lop, ngaySinh, gioiTinh, monVan, monToan);
                themVao(ktn);
            }
            
        }
        br.close();
        fr.close();
    } catch (Exception e) {
        
    }
}  
public void ghiFile(String tenFile){
    try {
        FileWriter fw=new FileWriter(tenFile);
        BufferedWriter bw=new BufferedWriter(fw);
        for (HocSinh hs : arr) {
            bw.write(hs.toString());
            bw.newLine();
        }
        bw.close();
        fw.close();
    } catch (Exception e) {
    }
}


public boolean xoaTheoMaHS(String maHS) {
        for (HocSinh hs : arr) {
            if (hs.getMaHS().equalsIgnoreCase(maHS)) {
                arr.remove(hs);
                return true;
            }
        }
        return false;
    }

 public ArrayList<HocSinh> getDSSVGioi(){
    ArrayList<HocSinh> b=new ArrayList<>();
        for (HocSinh hs : arr) {
            if (hs.xepLoai().equalsIgnoreCase("Giỏi")) {
                b.add(hs);
            }
        }
        return b;
 }


public HocSinh timTheoMaHS(String maHS){
    for (HocSinh hs : arr) {
        if (hs.getMaHS().equalsIgnoreCase(maHS)) {
            return hs;
        }
    }return null;
}

 public ArrayList<HocSinh> getDSTheoLop(String lop){
    ArrayList<HocSinh> b=new ArrayList<>();
        for (HocSinh hs : arr) {
            if (hs.lop.equalsIgnoreCase(lop)) {
                b.add(hs);
            }
        }
        return b;
    }

public ArrayList<HocSinh> getDSHS(){
     return arr;
 }   
 
  public void sapxep(){
        for(int i=0;i<arr.size();i++){
            for(int j=i+1;j<arr.size();j++){
                if(arr.get(i).diemTB()>arr.get(j).diemTB()){
                    HocSinh hs=arr.set(i, arr.get(i));
                    arr.set(i,arr.get(j));
                    arr.set(j, hs);
                }
            }
        }
    
    }

   public ArrayList<HocSinh> getDSTheoXepLoai(String xepLoai){
    ArrayList<HocSinh> b=new ArrayList<>();
        for (HocSinh hs : arr) {
            if (hs.xepLoai().equalsIgnoreCase(xepLoai)) {
                b.add(hs);
            }
        }
        return b;
    }
    
    
}
