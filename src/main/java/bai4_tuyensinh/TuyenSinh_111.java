package bai4_tuyensinh;

import javax.swing.*;
import java.util.ArrayList;

public class TuyenSinh_111 {
    private ArrayList<ThiSinh_111> danhSach_121;

    public TuyenSinh_111() {
        danhSach_121 = new ArrayList<>();
    }

    public void nhapThiSinh_121() {
        String khoi_121 = JOptionPane.showInputDialog("Nhap khoi (A/B/C):");
        String sbd_121 = JOptionPane.showInputDialog("Nhap so bao danh:");
        String hoten_121 = JOptionPane.showInputDialog("Nhap ho ten:");
        String diachi_121 = JOptionPane.showInputDialog("Nhap dia chi:");
        String uutien_121 = JOptionPane.showInputDialog("Nhap dien uu tien:");

        if (khoi_121.equalsIgnoreCase("A")) {
            danhSach_121.add(new ThiSinhKhoiA_111(sbd_121, hoten_121, diachi_121, uutien_121));
        } else if (khoi_121.equalsIgnoreCase("B")) {
            danhSach_121.add(new ThiSinhKhoiB_111(sbd_121, hoten_121, diachi_121, uutien_121));
        } else if (khoi_121.equalsIgnoreCase("C")) {
            danhSach_121.add(new ThiSinhKhoiC_111(sbd_121, hoten_121, diachi_121, uutien_121));
        }
    }

    public void hienThiTatCa_121() {
        for (ThiSinh_111 ts : danhSach_121) {
            ts.hienThiThongTin_121();
        }
    }

    public void timKiemTheoSBD_121(String sbd_121) {
        for (ThiSinh_111 ts : danhSach_121) {
            if (ts.getSoBaoDanh_121().equalsIgnoreCase(sbd_121)) {
                ts.hienThiThongTin_121();
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Khong tim thay thi sinh co SBD: " + sbd_121);
    }
}
