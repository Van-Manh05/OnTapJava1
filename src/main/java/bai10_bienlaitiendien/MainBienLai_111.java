package bai10_bienlaitiendien;

import javax.swing.JOptionPane;

public class MainBienLai_111 {
    public static void main(String[] args) {
        int n_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so ho su dung dien: "));
        BienLai_111[] dsBienLai_121 = new BienLai_111[n_121];

        for (int i = 0; i < n_121; i++) {
            JOptionPane.showMessageDialog(null, "Nhap thong tin cho ho thu " + (i + 1));

            String hoTen_121 = JOptionPane.showInputDialog("Nhap ho ten chu ho: ");
            String soNha_121 = JOptionPane.showInputDialog("Nhap so nha: ");
            String maCongTo_121 = JOptionPane.showInputDialog("Nhap ma cong to: ");
            int chiSoCu_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap chi so cu: "));
            int chiSoMoi_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap chi so moi: "));

            KhachHang_111 kh_121 = new KhachHang_111(hoTen_121, soNha_121, maCongTo_121);
            dsBienLai_121[i] = new BienLai_111(kh_121, chiSoCu_121, chiSoMoi_121);
        }

        StringBuilder kq_121 = new StringBuilder("DANH SACH BIEN LAI:\n");
        for (BienLai_111 bl_121 : dsBienLai_121) {
            kq_121.append(bl_121.hienThiBienLai_121()).append("\n");
        }

        JOptionPane.showMessageDialog(null, kq_121.toString());
    }
}
