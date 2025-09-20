package bai3_tailieu;

public class Bao_111 extends TaiLieu_111 {
    private String ngayPhatHanh_121;

    public Bao_111(String maTaiLieu_121, String nhaXuatBan_121, int soBanPhatHanh_121,
                   String ngayPhatHanh_121) {
        super(maTaiLieu_121, nhaXuatBan_121, soBanPhatHanh_121);
        this.ngayPhatHanh_121 = ngayPhatHanh_121;
    }

    @Override
    public void hienThiThongTin_121() {
        String kq = "Bao:\nMa tai lieu: " + maTaiLieu_121
                + "\nNha xuat ban: " + nhaXuatBan_121
                + "\nSo ban phat hanh: " + soBanPhatHanh_121
                + "\nNgay phat hanh: " + ngayPhatHanh_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
