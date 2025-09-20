package bai4_tuyensinh;

public class ThiSinh_111 {
    protected String soBaoDanh_121;
    protected String hoTen_121;
    protected String diaChi_121;
    protected String uuTien_121;

    public ThiSinh_111(String soBaoDanh_121, String hoTen_121, String diaChi_121, String uuTien_121) {
        this.soBaoDanh_121 = soBaoDanh_121;
        this.hoTen_121 = hoTen_121;
        this.diaChi_121 = diaChi_121;
        this.uuTien_121 = uuTien_121;
    }

    public String getSoBaoDanh_121() {
        return soBaoDanh_121;
    }

    public void hienThiThongTin_121() {
        String kq = "So bao danh: " + soBaoDanh_121
                + "\nHo ten: " + hoTen_121
                + "\nDia chi: " + diaChi_121
                + "\nUu tien: " + uuTien_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
