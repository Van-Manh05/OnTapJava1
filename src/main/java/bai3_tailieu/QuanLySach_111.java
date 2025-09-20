package bai3_tailieu;

import javax.swing.*;
import java.util.ArrayList;

public class QuanLySach_111 {
    private ArrayList<TaiLieu_111> danhSach_121;

    public QuanLySach_111() {
        danhSach_121 = new ArrayList<>();
    }

    public void nhapTaiLieuSwing_121() {
        String loai_121 = JOptionPane.showInputDialog("Nhap loai (sach/tapchi/bao):");
        String ma_121 = JOptionPane.showInputDialog("Nhap ma tai lieu:");
        String nxb_121 = JOptionPane.showInputDialog("Nhap nha xuat ban:");
        int soban_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so ban phat hanh:"));

        if (loai_121.equalsIgnoreCase("sach")) {
            String tacgia_121 = JOptionPane.showInputDialog("Nhap ten tac gia:");
            int sotrang_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so trang:"));
            danhSach_121.add(new Sach_111(ma_121, nxb_121, soban_121, tacgia_121, sotrang_121));
        } else if (loai_121.equalsIgnoreCase("tapchi")) {
            int soPhatHanh_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so phat hanh:"));
            int thangPhatHanh_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap thang phat hanh:"));
            danhSach_121.add(new TapChi_111(ma_121, nxb_121, soban_121, soPhatHanh_121, thangPhatHanh_121));
        } else if (loai_121.equalsIgnoreCase("bao")) {
            String ngayPhatHanh_121 = JOptionPane.showInputDialog("Nhap ngay phat hanh:");
            danhSach_121.add(new Bao_111(ma_121, nxb_121, soban_121, ngayPhatHanh_121));
        }
    }

    public void timKiemTheoLoai_121(String loai_121) {
        for (TaiLieu_111 tl : danhSach_121) {
            if ((loai_121.equalsIgnoreCase("sach") && tl instanceof Sach_111)
                    || (loai_121.equalsIgnoreCase("tapchi") && tl instanceof TapChi_111)
                    || (loai_121.equalsIgnoreCase("bao") && tl instanceof Bao_111)) {
                tl.hienThiThongTin_121();
            }
        }
    }

    public void timKiemTheoMa_121(String ma_121) {
        for (TaiLieu_111 tl : danhSach_121) {
            if (tl.getMaTaiLieu_121().equalsIgnoreCase(ma_121)) {
                tl.hienThiThongTin_121();
            }
        }
    }

    public void hienThiTatCa_121() {
        for (TaiLieu_111 tl : danhSach_121) {
            tl.hienThiThongTin_121();
        }
    }
}
