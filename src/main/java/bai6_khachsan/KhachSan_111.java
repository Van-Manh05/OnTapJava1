package bai6_khachsan;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class KhachSan_111 {
    private ArrayList<KhachTro_111> danhSachKhach_121 = new ArrayList<>();

    public void themKhach_121() {
        String hoTen_121 = JOptionPane.showInputDialog("Nhap ho ten:");
        String ngaySinh_121 = JOptionPane.showInputDialog("Nhap ngay sinh:");
        String cmnd_121 = JOptionPane.showInputDialog("Nhap so CMND:");
        int soNgayTro_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so ngay tro:"));
        String loaiPhong_121 = JOptionPane.showInputDialog("Nhap loai phong:");
        double giaPhong_121 = Double.parseDouble(JOptionPane.showInputDialog("Nhap gia phong:"));

        KhachTro_111 khach_121 = new KhachTro_111(hoTen_121, ngaySinh_121, cmnd_121, soNgayTro_121, loaiPhong_121, giaPhong_121);
        danhSachKhach_121.add(khach_121);
        JOptionPane.showMessageDialog(null, "Da them khach tro thanh cong!");
    }

    public void hienThiDanhSach_121() {
        if (danhSachKhach_121.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Khong co khach nao trong danh sach.");
        } else {
            StringBuilder sb_121 = new StringBuilder();
            for (KhachTro_111 khach_121 : danhSachKhach_121) {
                sb_121.append(khach_121.hienThiThongTin_121()).append("-------------------\n");
            }
            JOptionPane.showMessageDialog(null, sb_121.toString());
        }
    }

    public void timTheoCMND_121() {
        String cmnd_121 = JOptionPane.showInputDialog("Nhap so CMND can tim:");
        for (KhachTro_111 khach_121 : danhSachKhach_121) {
            if (khach_121.getCmnd_121().equals(cmnd_121)) {
                JOptionPane.showMessageDialog(null, khach_121.hienThiThongTin_121());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Khong tim thay khach co CMND nay.");
    }

    public void xoaKhach_121() {
        String cmnd_121 = JOptionPane.showInputDialog("Nhap so CMND khach muon xoa:");
        KhachTro_111 khachXoa_121 = null;
        for (KhachTro_111 khach_121 : danhSachKhach_121) {
            if (khach_121.getCmnd_121().equals(cmnd_121)) {
                khachXoa_121 = khach_121;
                break;
            }
        }
        if (khachXoa_121 != null) {
            danhSachKhach_121.remove(khachXoa_121);
            JOptionPane.showMessageDialog(null, "Da xoa khach tro thanh cong!");
        } else {
            JOptionPane.showMessageDialog(null, "Khong tim thay khach co CMND nay.");
        }
    }
}
