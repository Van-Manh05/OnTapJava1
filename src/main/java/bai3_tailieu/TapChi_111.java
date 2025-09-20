package bai3_tailieu;

public class TapChi_111 extends TaiLieu_111 {
    private int soPhatHanh_121;
    private int thangPhatHanh_121;

    public TapChi_111(String maTaiLieu_121, String nhaXuatBan_121, int soBanPhatHanh_121,
                      int soPhatHanh_121, int thangPhatHanh_121) {
        super(maTaiLieu_121, nhaXuatBan_121, soBanPhatHanh_121);
        this.soPhatHanh_121 = soPhatHanh_121;
        this.thangPhatHanh_121 = thangPhatHanh_121;
    }

    @Override
    public void hienThiThongTin_121() {
        String kq = "Tap chi:\nMa tai lieu: " + maTaiLieu_121
                + "\nNha xuat ban: " + nhaXuatBan_121
                + "\nSo ban phat hanh: " + soBanPhatHanh_121
                + "\nSo phat hanh: " + soPhatHanh_121
                + "\nThang phat hanh: " + thangPhatHanh_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
