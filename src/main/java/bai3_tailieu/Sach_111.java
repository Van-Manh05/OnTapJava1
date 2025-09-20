package bai3_tailieu;

public class Sach_111 extends TaiLieu_111 {
    private String tacGia_121;
    private int soTrang_121;

    public Sach_111(String maTaiLieu_121, String nhaXuatBan_121, int soBanPhatHanh_121,
                    String tacGia_121, int soTrang_121) {
        super(maTaiLieu_121, nhaXuatBan_121, soBanPhatHanh_121);
        this.tacGia_121 = tacGia_121;
        this.soTrang_121 = soTrang_121;
    }

    @Override
    public void hienThiThongTin_121() {
        String kq = "Sach:\nMa tai lieu: " + maTaiLieu_121
                + "\nNha xuat ban: " + nhaXuatBan_121
                + "\nSo ban phat hanh: " + soBanPhatHanh_121
                + "\nTac gia: " + tacGia_121
                + "\nSo trang: " + soTrang_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
