package bai10_bienlaitiendien;

public class BienLai_111 {
    private KhachHang_111 khachHang_121;
    private int chiSoCu_121;
    private int chiSoMoi_121;

    public BienLai_111(KhachHang_111 khachHang_121, int chiSoCu_121, int chiSoMoi_121) {
        this.khachHang_121 = khachHang_121;
        this.chiSoCu_121 = chiSoCu_121;
        this.chiSoMoi_121 = chiSoMoi_121;
    }

    public int tinhTienDien_121() {
        return (chiSoMoi_121 - chiSoCu_121) * 750;
    }

    public String hienThiBienLai_121() {
        return khachHang_121.hienThiThongTin_121() + 
               "\nChi so cu: " + chiSoCu_121 + 
               "\nChi so moi: " + chiSoMoi_121 + 
               "\nTien phai tra: " + tinhTienDien_121() + " VND\n";
    }
}
