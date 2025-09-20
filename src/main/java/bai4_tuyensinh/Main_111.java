package bai4_tuyensinh;

import javax.swing.*;

public class Main_111 {
    public static void main(String[] args) {
        TuyenSinh_111 ts = new TuyenSinh_111();

        while (true) {
            String chon = JOptionPane.showInputDialog(
                    "Chon chuc nang:\n1. Them thi sinh\n2. Hien thi tat ca\n3. Tim theo SBD\n0. Thoat");

            if (chon == null || chon.equals("0")) break;

            switch (chon) {
                case "1":
                    ts.nhapThiSinh_121();
                    break;
                case "2":
                    ts.hienThiTatCa_121();
                    break;
                case "3":
                    String sbd = JOptionPane.showInputDialog("Nhap so bao danh can tim:");
                    ts.timKiemTheoSBD_121(sbd);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le!");
            }
        }
    }
}
