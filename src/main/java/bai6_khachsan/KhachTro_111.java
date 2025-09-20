package bai6_khachsan;

public class KhachTro_111 extends Nguoi_111 {
    private int soNgayTro_121;
    private String loaiPhong_121;
    private double giaPhong_121;

    public KhachTro_111(String hoTen_121, String ngaySinh_121, String cmnd_121,
                        int soNgayTro_121, String loaiPhong_121, double giaPhong_121) {
        super(hoTen_121, ngaySinh_121, cmnd_121);
        this.soNgayTro_121 = soNgayTro_121;
        this.loaiPhong_121 = loaiPhong_121;
        this.giaPhong_121 = giaPhong_121;
    }

    public int getSoNgayTro_121() {
        return soNgayTro_121;
    }

    public double tinhTien_121() {
        return soNgayTro_121 * giaPhong_121;
    }

    @Override
    public String hienThiThongTin_121() {
        return super.hienThiThongTin_121()
             + "So ngay tro: " + soNgayTro_121 + "\n"
             + "Loai phong: " + loaiPhong_121 + "\n"
             + "Gia phong: " + giaPhong_121 + "\n"
             + "Tong tien: " + tinhTien_121() + "\n";
    }
}
