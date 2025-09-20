package bai2_canbo;

import java.util.ArrayList;

public class QLCB_111 {
    private ArrayList<CanBo_111> danhSach_121;

    public QLCB_111() {
        danhSach_121 = new ArrayList<>();
    }

    public void themCanBo(CanBo_111 cb) {
        danhSach_121.add(cb);
    }

    public ArrayList<CanBo_111> timKiemTheoTen(String ten) {
        ArrayList<CanBo_111> kq = new ArrayList<>();
        for (CanBo_111 cb : danhSach_121) {
            if (cb.getHoTen().equalsIgnoreCase(ten)) {
                kq.add(cb);
            }
        }
        return kq;
    }

    public ArrayList<CanBo_111> getDanhSach() {
        return danhSach_121;
    }
}
