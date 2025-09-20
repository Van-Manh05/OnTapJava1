package bai4_tuyensinh;

public class ThiSinhKhoiB_111 extends ThiSinh_111 {
    private String monThi_121 = "Toan, Hoa, Sinh";

    public ThiSinhKhoiB_111(String soBaoDanh_121, String hoTen_121, String diaChi_121, String uuTien_121) {
        super(soBaoDanh_121, hoTen_121, diaChi_121, uuTien_121);
    }

    @Override
    public void hienThiThongTin_121() {
        String kq = "Thi sinh khoi B:\nSo bao danh: " + soBaoDanh_121
                + "\nHo ten: " + hoTen_121
                + "\nDia chi: " + diaChi_121
                + "\nUu tien: " + uuTien_121
                + "\nMon thi: " + monThi_121;
        javax.swing.JOptionPane.showMessageDialog(null, kq);
    }
}
