package bai6_khachsan;

import javax.swing.JOptionPane;

public class bai6_khachsan {
    public static void main(String[] args) {
        KhachSan_111 khachSan_121 = new KhachSan_111();
        int luaChon_121 = -1;

        do {
            String menu_121 = "--- MENU ---\n"
                    + "1. Them khach tro\n"
                    + "2. Hien thi danh sach khach tro\n"
                    + "3. Tim khach theo CMND\n"
                    + "4. Xoa khach theo CMND\n"
                    + "0. Thoat\n"
                    + "Nhap lua chon:";
            String input_121 = JOptionPane.showInputDialog(menu_121);

            // Nếu người dùng nhấn Cancel hoặc đóng cửa sổ
            if (input_121 == null) {
                JOptionPane.showMessageDialog(null, "Ban da thoat chuong trinh.");
                break;
            }

            // Nếu người dùng nhập rỗng
            if (input_121.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui long nhap lua chon hop le!");
                continue;
            }

            try {
                luaChon_121 = Integer.parseInt(input_121);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Nhap so hop le!");
                continue;
            }

            switch (luaChon_121) {
                case 1:
                    khachSan_121.themKhach_121();
                    break;
                case 2:
                    khachSan_121.hienThiDanhSach_121();
                    break;
                case 3:
                    khachSan_121.timTheoCMND_121();
                    break;
                case 4:
                    khachSan_121.xoaKhach_121();
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Thoat chuong trinh.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Lua chon khong hop le.");
            }
        } while (luaChon_121 != 0);
    }
}
