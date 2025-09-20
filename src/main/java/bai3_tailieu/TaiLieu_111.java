package bai3_tailieu;

public class TaiLieu_111 {
    protected String maTaiLieu_121;
    protected String nhaXuatBan_121;
    protected int soBanPhatHanh_121;

    public TaiLieu_111(String maTaiLieu_121, String nhaXuatBan_121, int soBanPhatHanh_121) {
        this.maTaiLieu_121 = maTaiLieu_121;
        this.nhaXuatBan_121 = nhaXuatBan_121;
        this.soBanPhatHanh_121 = soBanPhatHanh_121;
    }

    public String getMaTaiLieu_121() {
        return maTaiLieu_121;
    }

    public void hienThiThongTin_121() {
        String kq = "Ma tai lieu: " + maTaiLieu_121
                + "\nNha xuat ban: " + nhaXuatBan_121
                + "\nSo ban phat hanh: " + soBanPhatHanh_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
