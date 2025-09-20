package bai6_khachsan;

public class Nguoi_111 {
    private String hoTen_121;
    private String ngaySinh_121;
    private String cmnd_121;

    public Nguoi_111(String hoTen_121, String ngaySinh_121, String cmnd_121) {
        this.hoTen_121 = hoTen_121;
        this.ngaySinh_121 = ngaySinh_121;
        this.cmnd_121 = cmnd_121;
    }

    public String getHoTen_121() {
        return hoTen_121;
    }

    public String getNgaySinh_121() {
        return ngaySinh_121;
    }

    public String getCmnd_121() {
        return cmnd_121;
    }

    public String hienThiThongTin_121() {
        return "Ho ten: " + hoTen_121 + "\n"
             + "Ngay sinh: " + ngaySinh_121 + "\n"
             + "CMND: " + cmnd_121 + "\n";
    }
}
