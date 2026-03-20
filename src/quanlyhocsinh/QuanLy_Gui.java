
package quanlyhocsinh;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import static java.lang.System.exit;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.DefaultTableModel;


public class QuanLy_Gui extends javax.swing.JFrame {
    DanhSachHocSinh  dshs;
    DefaultTableModel model;

    
    public QuanLy_Gui() {
        initComponents();
        myInit();
    }
    public void myInit(){
        setTitle("Chương trình quản lý học sinh khối 12");
        setLocationRelativeTo(null);
        dshs = new DanhSachHocSinh();
        model = (DefaultTableModel) tbHocSinh.getModel();
        tbHocSinh.setModel(model);       
        ButtonGroup group = new ButtonGroup();
        group.add(radioNu);
        group.add(radioNam);
        docFile();
              
    }
    
       public void docFile() {
        dshs.docFile("input.txt");
        inDS();
        
        
    }
      public void ghiFile(){
        dshs.docFile("ghi.txt");
        inDS();
    }
      public boolean kiemTraMaHS(String maHS){
          for (HocSinh hs : dshs.getDSHS()) {
              if(hs.getMaHS().equalsIgnoreCase(maHS)){
                  return true;
              }
          }return false;
      }
    
    public void inDS(){
    xoaBang();
    for (HocSinh hs : dshs.arr) {
        them1DongVaoTable(hs);
        
    }
    }
    
     public  void xoaBang(){
        int n=tbHocSinh.getRowCount();
        
        for (int i = n
                ; i > 0; i--) {
            model.removeRow(i-1);
            
        }
    }
     
     
     
     
      public void them1DongVaoTable(IHocSinh hs) {
        if (hs instanceof KhoiXaHoi) {
            model.addRow(new Object[]{((KhoiXaHoi) hs).getMaHS(), ((KhoiXaHoi) hs).getHoTen(),
                HocSinh.chuyenNgayThanhChuoi(((KhoiXaHoi) hs).getNgaySinh()),
            HocSinh.chuyenGioiTinhThanhChuoi(((KhoiXaHoi) hs).isGioiTinh()),((KhoiXaHoi) hs).getLop(), ((KhoiXaHoi) hs).getMonVan(),
            ((KhoiXaHoi) hs).getMonToan(), ((KhoiXaHoi) hs).getMonLichSu(),"",
            hs.diemTB(),((KhoiXaHoi) hs).xepLoai()});
        } else {
            KhoiTuNhien ktn = (KhoiTuNhien) hs;
            model.addRow(new Object[]{ktn.getMaHS(),
                ktn.getHoTen(),HocSinh.chuyenNgayThanhChuoi(ktn.ngaySinh),
                HocSinh.chuyenGioiTinhThanhChuoi(ktn.isGioiTinh()),ktn.getLop(),ktn.getMonVan(),ktn.getMonToan(),
                "",ktn.getMonHoa(),ktn.diemTB(),ktn.xepLoai()});
        }
    }
      
       public KhoiXaHoi nhapKhoiXH() {
        String maHS=txtMaHs.getText();
        String ten = txtHoTen.getText();
        String lop = txtLop.getText();
        Date ngaySinh = HocSinh.chuyenChuoiThanhNgay(txtNgaySinh.getText());
        boolean gioiTinh=(radioNam.isSelected()?true:false);                         
        float MonVan = Float.parseFloat(txtMonVan.getText());
        float MonToan = Float.parseFloat(txtMonToan.getText());
        float MonLichSu = Float.parseFloat(txtMonSu.getText());   
        KhoiXaHoi kxh=new KhoiXaHoi(MonLichSu, maHS, ten, lop, ngaySinh, gioiTinh, MonVan, MonToan);
        return kxh;
    }
       
       public KhoiTuNhien nhapKhoiTN() {
        String maHS=txtMaHs.getText();
        String ten = txtHoTen.getText();
        String lop = txtLop.getText();
        Date ngaySinh = HocSinh.chuyenChuoiThanhNgay(txtNgaySinh.getText());
        boolean gioiTinh=(radioNam.isSelected()?true:false);                         
        float MonVan = Float.parseFloat(txtMonVan.getText());
        float MonToan = Float.parseFloat(txtMonToan.getText());
        float MonHoa = Float.parseFloat(txtMonHoa.getText());           
        KhoiTuNhien ktn=new KhoiTuNhien(MonHoa, maHS, ten, lop, ngaySinh, gioiTinh, MonVan, MonToan);
        return ktn;
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane1 = new javax.swing.JLayeredPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbHocSinh = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtMaHs = new javax.swing.JTextField();
        txtHoTen = new javax.swing.JTextField();
        txtLop = new javax.swing.JTextField();
        txtNgaySinh = new javax.swing.JTextField();
        txtMonVan = new javax.swing.JTextField();
        txtMonToan = new javax.swing.JTextField();
        txtMonSu = new javax.swing.JTextField();
        txtMonHoa = new javax.swing.JTextField();
        radioNu = new javax.swing.JRadioButton();
        radioNam = new javax.swing.JRadioButton();
        comboHocSinh = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btThemMoi = new javax.swing.JButton();
        btInDS = new javax.swing.JButton();
        btXoa = new javax.swing.JButton();
        btGhiFile = new javax.swing.JButton();
        btThoat = new javax.swing.JButton();
        btTimKiem = new javax.swing.JButton();
        btSapXep = new javax.swing.JButton();
        btCapNhat = new javax.swing.JButton();
        btInDSHSGioi = new javax.swing.JButton();
        btInDSHSTheoLoai = new javax.swing.JButton();
        btInTheoDSLop = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tbHocSinh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã HS", "Họ tên", "Ngày Sinh", "Giới tính", "Lớp", "Văn", "Toán", "Lịch sử", "Hóa ", "Điểm TB", "Xếp loại"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbHocSinh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbHocSinhMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbHocSinh);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 255), 2), "Thông tin HS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(255, 0, 153))); // NOI18N
        jPanel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Mã học sinh");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Họ tên");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Lớp");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Ngày sinh");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Môn văn");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Giới tính");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("Môn toán");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Môn lịch sử");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setText("Môn hóa");

        txtHoTen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHoTenActionPerformed(evt);
            }
        });

        radioNu.setText("Nữ");

        radioNam.setText("Nam");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(txtMaHs, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtMonVan, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtMonToan, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtMonSu, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtMonHoa, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtLop, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(17, 17, 17))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(radioNam, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(radioNu, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaHs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(txtLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(radioNam)
                    .addComponent(radioNu))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMonVan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtMonToan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtMonSu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtMonHoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        comboHocSinh.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        comboHocSinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Khối xã hội", "Khối tự nhiên" }));
        comboHocSinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboHocSinhActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 51, 102));
        jLabel2.setText("Khối lớp");

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 255), 2), "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI", 1, 18), new java.awt.Color(255, 0, 153))); // NOI18N

        btThemMoi.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btThemMoi.setText("Thêm mới");
        btThemMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btThemMoiActionPerformed(evt);
            }
        });

        btInDS.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btInDS.setText("In DS");
        btInDS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btInDSActionPerformed(evt);
            }
        });

        btXoa.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btXoa.setText("Xóa");
        btXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btXoaActionPerformed(evt);
            }
        });

        btGhiFile.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btGhiFile.setText("Ghi file");
        btGhiFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btGhiFileActionPerformed(evt);
            }
        });

        btThoat.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btThoat.setText("Thoát");
        btThoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btThoatActionPerformed(evt);
            }
        });

        btTimKiem.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btTimKiem.setText("Tìm kiếm");
        btTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btTimKiemActionPerformed(evt);
            }
        });

        btSapXep.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btSapXep.setText("Sắp xếp ĐTB");
        btSapXep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btSapXepActionPerformed(evt);
            }
        });

        btCapNhat.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btCapNhat.setText("Cập nhật");
        btCapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCapNhatActionPerformed(evt);
            }
        });

        btInDSHSGioi.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btInDSHSGioi.setText("In DSHS Giỏi");
        btInDSHSGioi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btInDSHSGioiActionPerformed(evt);
            }
        });

        btInDSHSTheoLoai.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btInDSHSTheoLoai.setText("In DSHS theo xếp loại");
        btInDSHSTheoLoai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btInDSHSTheoLoaiActionPerformed(evt);
            }
        });

        btInTheoDSLop.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btInTheoDSLop.setText("In theo DS lớp");
        btInTheoDSLop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btInTheoDSLopActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btThemMoi)
                        .addGap(62, 62, 62)
                        .addComponent(btInDS)
                        .addGap(61, 61, 61))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btGhiFile, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(57, 57, 57)
                        .addComponent(btXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btInDSHSGioi)
                        .addGap(63, 63, 63)
                        .addComponent(btSapXep)
                        .addGap(67, 67, 67)
                        .addComponent(btTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(btCapNhat)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btInDSHSTheoLoai)
                        .addGap(59, 59, 59)
                        .addComponent(btInTheoDSLop)
                        .addGap(62, 62, 62)
                        .addComponent(btThoat, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(90, 90, 90))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btInDSHSGioi, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btThemMoi)
                        .addComponent(btInDS)
                        .addComponent(btCapNhat)
                        .addComponent(btTimKiem)
                        .addComponent(btSapXep)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btGhiFile)
                    .addComponent(btXoa)
                    .addComponent(btThoat)
                    .addComponent(btInDSHSTheoLoai)
                    .addComponent(btInTheoDSLop))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 0, 153));
        jLabel3.setText("QUẢN LÝ HỌC SINH LỚP 12");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(comboHocSinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(297, 297, 297)
                                .addComponent(jLabel3)
                                .addGap(0, 331, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(comboHocSinh, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtHoTenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoTenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoTenActionPerformed

    private void btThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btThoatActionPerformed
int i=JOptionPane.showConfirmDialog(null, "Bạn có muốn thoát hay không?", "Thông báo!", JOptionPane.YES_NO_OPTION);
        if(i==JOptionPane.YES_OPTION){
            exit(0);
        }else{
            
        }        // TODO add your handling code here:
    }//GEN-LAST:event_btThoatActionPerformed

    private void btThemMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btThemMoiActionPerformed
           if (comboHocSinh.getSelectedIndex()==0) {
            KhoiXaHoi kxh= nhapKhoiXH();
            dshs.themVao(kxh);
            them1DongVaoTable(kxh);
        } else {
            KhoiTuNhien ktn= nhapKhoiTN();
            dshs.themVao(ktn);
            them1DongVaoTable(ktn);
        }
    }//GEN-LAST:event_btThemMoiActionPerformed

    private void btInDSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btInDSActionPerformed
          xoaBang();
        for (HocSinh hs : dshs.arr) {
            them1DongVaoTable(hs);
        }
                    
    }//GEN-LAST:event_btInDSActionPerformed

    private void btXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btXoaActionPerformed
  
        String maHS=JOptionPane.showInputDialog("Nhập mã HS cần xóa");
        
        if (dshs.xoaTheoMaHS(maHS)) {
            JOptionPane.showMessageDialog(null, "Xóa thành công");
            inDS();
        } else {
            JOptionPane.showMessageDialog(null, "Không tìm thấy!");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_btXoaActionPerformed

    private void btGhiFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btGhiFileActionPerformed
        String tenFile=JOptionPane.showInputDialog("Nhập tên file");
        dshs.ghiFile(tenFile);
        Path p= Paths.get(tenFile);
        File f=new File("D:\\ĐỒ ÁN CS311\\QuanLyHocSinh\\"+p);
        Desktop d=Desktop.getDesktop();
        if (f.exists()) {
             try {
                 d.open(f);
             } catch (IOException ex) {
                 Logger.getLogger(QuanLy_Gui.class.getName()).log(Level.SEVERE, null, ex);
             }
        }
        JOptionPane.showMessageDialog(null, "Ghi file thành công!");
        // TODO add your handling code here:
    }//GEN-LAST:event_btGhiFileActionPerformed

    private void btTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btTimKiemActionPerformed
        String maHS=JOptionPane.showInputDialog("Nhập mã HS cần tìm");
        HocSinh tv=dshs.timTheoMaHS(maHS);
        if (tv!=null) {
            xoaBang();
            them1DongVaoTable(tv);
        } else {
            JOptionPane.showMessageDialog(null, "Không tìm thấy!");
        }
    }//GEN-LAST:event_btTimKiemActionPerformed

    private void btSapXepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSapXepActionPerformed
        xoaBang();
         dshs.sapxep();
         inDS();  // TODO add your handling code here:
    }//GEN-LAST:event_btSapXepActionPerformed

    private void btCapNhatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCapNhatActionPerformed
        HocSinh hs = dshs.timTheoMaHS(txtMaHs.getText());
        if (hs == null) {
            JOptionPane.showMessageDialog(null, "Không tìm thấy!");
        } else {
            hs.setMaHS(txtMaHs.getText());
            hs.setHoTen(txtHoTen.getText());
            hs.setNgaySinh(HocSinh.chuyenChuoiThanhNgay(txtNgaySinh.getText()));
            hs.setGioiTinh(radioNam.isSelected() ? true : false);
            hs.setLop(txtLop.getText());
            hs.setMonVan(Float.parseFloat(txtMonVan.getText()));
            hs.setMonToan(Float.parseFloat(txtMonToan.getText()));
        
            if (hs instanceof KhoiXaHoi) {
                ((KhoiXaHoi) hs).setMonLichSu(Float.parseFloat(txtMonSu.getText()));
                
            }
            if (hs instanceof KhoiTuNhien) {
                ((KhoiTuNhien) hs).setMonHoa(Float.parseFloat(txtMonHoa.getText()));
                
            }
    
            
            
            
            xoaBang();
            them1DongVaoTable(hs);
        }
    }//GEN-LAST:event_btCapNhatActionPerformed

    private void tbHocSinhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbHocSinhMouseClicked
        int i = tbHocSinh.getSelectedRow();
        if (evt.getClickCount() == 2) {
            txtMaHs.setText(model.getValueAt(i, 0).toString());
            txtHoTen.setText(model.getValueAt(i, 1).toString());
           txtNgaySinh.setText(model.getValueAt(i, 2).toString());
            if (model.getValueAt(i, 3).toString().equalsIgnoreCase("Nam")) {
                radioNam.setSelected(true);
            } else {
                radioNu.setSelected(true);
            }
            comboHocSinh.setSelectedItem(model.getValueAt(i, 4).toString());
            txtMonVan.setText(model.getValueAt(i, 5).toString());
            txtMonToan.setText(model.getValueAt(i, 6).toString());
            txtMonSu.setText(model.getValueAt(i, 7).toString());
            txtMonHoa.setText(model.getValueAt(i, 8).toString());
        }
    }//GEN-LAST:event_tbHocSinhMouseClicked

    private void btInDSHSGioiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btInDSHSGioiActionPerformed
      xoaBang();
        for (HocSinh sv : dshs.getDSSVGioi()) {
            them1DongVaoTable(sv);
        }
    }//GEN-LAST:event_btInDSHSGioiActionPerformed

    private void btInDSHSTheoLoaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btInDSHSTheoLoaiActionPerformed
        String xepLoai = JOptionPane.showInputDialog("Nhập xếp loại");
        xoaBang();
        for (HocSinh hs : dshs.getDSTheoXepLoai(xepLoai)) {
            them1DongVaoTable(hs);
        }  // TODO add your handling code here:
    }//GEN-LAST:event_btInDSHSTheoLoaiActionPerformed

    private void btInTheoDSLopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btInTheoDSLopActionPerformed
 String lop = JOptionPane.showInputDialog("Nhập lớp cần in ra");
        xoaBang();
        for (HocSinh hs : dshs.getDSTheoLop(lop)) {
            them1DongVaoTable(hs);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_btInTheoDSLopActionPerformed

    private void comboHocSinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboHocSinhActionPerformed
       if( comboHocSinh.getSelectedIndex()==0){
            txtMonVan.setEnabled(true);
            txtMonToan.setEnabled(true);
            txtMonSu.setEnabled(true);           
            txtMonHoa.setEnabled(false);
            }
        else{
            txtMonVan.setEnabled(true);
            txtMonToan.setEnabled(true);
            txtMonSu.setEnabled(true);           
            txtMonSu.setEnabled(false);
        }
    }//GEN-LAST:event_comboHocSinhActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(QuanLy_Gui.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(QuanLy_Gui.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(QuanLy_Gui.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(QuanLy_Gui.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new QuanLy_Gui().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btCapNhat;
    private javax.swing.JButton btGhiFile;
    private javax.swing.JButton btInDS;
    private javax.swing.JButton btInDSHSGioi;
    private javax.swing.JButton btInDSHSTheoLoai;
    private javax.swing.JButton btInTheoDSLop;
    private javax.swing.JButton btSapXep;
    private javax.swing.JButton btThemMoi;
    private javax.swing.JButton btThoat;
    private javax.swing.JButton btTimKiem;
    private javax.swing.JButton btXoa;
    private javax.swing.JComboBox<String> comboHocSinh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton radioNam;
    private javax.swing.JRadioButton radioNu;
    private javax.swing.JTable tbHocSinh;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtLop;
    private javax.swing.JTextField txtMaHs;
    private javax.swing.JTextField txtMonHoa;
    private javax.swing.JTextField txtMonSu;
    private javax.swing.JTextField txtMonToan;
    private javax.swing.JTextField txtMonVan;
    private javax.swing.JTextField txtNgaySinh;
    // End of variables declaration//GEN-END:variables
}
