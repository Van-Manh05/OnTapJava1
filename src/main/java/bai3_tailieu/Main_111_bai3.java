package bai3_tailieu;

import javax.swing.*;

public class Main_111_bai3 {
    public static void main(String[] args) {
        QuanLySach_111 ql = new QuanLySach_111();
        while (true) {
            String chon = JOptionPane.showInputDialog(
                    "Chon chuc nang:\n1. Them tai lieu\n2. Tim kiem theo loai\n3. Tim kiem theo ma\n4. Hien thi tat ca\n0. Thoat");
            if (chon == null || chon.equals("0")) break;

            switch (chon) {
                case "1":
                    ql.nhapTaiLieuSwing_121();
                    break;
                case "2":
                    String loai = JOptionPane.showInputDialog("Nhap loai (sach/tapchi/bao):");
                    ql.timKiemTheoLoai_121(loai);
                    break;
                case "3":
                    String ma = JOptionPane.showInputDialog("Nhap ma tai lieu:");
                    ql.timKiemTheoMa_121(ma);
                    break;
                case "4":
                    ql.hienThiTatCa_121();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le!");
            }
        }
    }
}
