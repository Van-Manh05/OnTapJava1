package bai10_bienlaitiendien;

public class KhachHang_111 {
    private String hoTen_121;
    private String soNha_121;
    private String maCongTo_121;

    public KhachHang_111(String hoTen_121, String soNha_121, String maCongTo_121) {
        this.hoTen_121 = hoTen_121;
        this.soNha_121 = soNha_121;
        this.maCongTo_121 = maCongTo_121;
    }

    public String getHoTen_121() {
        return hoTen_121;
    }

    public String getSoNha_121() {
        return soNha_121;
    }

    public String getMaCongTo_121() {
        return maCongTo_121;
    }

    public String hienThiThongTin_121() {
        return "Ho ten: " + hoTen_121 + 
               "\nSo nha: " + soNha_121 + 
               "\nMa cong to: " + maCongTo_121;
    }
}
