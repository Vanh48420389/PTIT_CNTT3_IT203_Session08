import java.util.Scanner;

public class BaiTapThucHanh {

    static class Student {
        String id;
        String name;
        double toan, ly, hoa;

        public Student(String id, String name, double toan, double ly, double hoa) {
            this.id = id;
            this.name = name;
            this.toan = toan;
            this.ly = ly;
            this.hoa = hoa;
        }

        public double getDTB() {
            return (toan + ly + hoa) / 3;
        }

        public String getXepLoai() {
            double dtb = getDTB();
            if (dtb >= 8) return "Giỏi";
            if (dtb >= 6.5) return "Khá";
            if (dtb >= 5) return "TB";
            return "Yếu";
        }

        public void inThongTin() {
            System.out.printf("| %-5s | %-15s | T:%4.1f | L:%4.1f | H:%4.1f | TB:%4.1f | %-4s |\n",
                    id, name, toan, ly, hoa, getDTB(), getXepLoai());
        }
    }

    // 2. Khai báo Mảng thường (Array)
    static Student[] list = new Student[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    // 3. Hàm Main
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ SV  ===");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Cập nhật (Sửa)");
            System.out.println("5. Xóa sinh viên");
            System.out.println("6. Thoát");
            System.out.print(" Chọn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) { choice = 0; }

            switch (choice) {
                case 1:
                    themMoi();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    timKiem();
                    break;
                case 4:
                    capNhat();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Thoát Chương Trình");
                    break;
                default:
                    System.out.println("Chọn sai, nhập lại!");
                    return;
            }
        }
    }


    // 1. Thêm mới
    static void themMoi() {
        if (count >= 100) {
            System.out.println("Danh sách đầy, không thể thêm!");
            return;
        }
        System.out.print("Nhập Mã SV: ");
        String id = sc.nextLine();

        // Kiểm tra trùng mã (Logic mảng)
        for(int i=0; i<count; i++){
            if(list[i].id.equals(id)){
                System.out.println("Lỗi: Mã này đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập Tên: ");
        String name = sc.nextLine();
        System.out.print("Điểm Toán: ");
        double t = Double.parseDouble(sc.nextLine());
        System.out.print("Điểm Lý: ");
        double l = Double.parseDouble(sc.nextLine());
        System.out.print("Điểm Hóa: ");
        double h = Double.parseDouble(sc.nextLine());

        list[count] = new Student(id, name, t, l, h);
        count++;
        System.out.println("Thêm thành công!");
    }

    // 2. Hiển thị
    static void hienThi() {
        if (count == 0) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("-----------------------------------------------------------------");
        for (int i = 0; i < count; i++) {
            list[i].inThongTin();
        }
        System.out.println("-----------------------------------------------------------------");
    }

    // 3. Tìm kiếm
    static void timKiem() {
        System.out.print("Nhập Mã cần tìm: ");
        String id = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (list[i].id.equals(id)) {
                list[i].inThongTin();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Không tìm thấy!");
    }

    // 4. CẬP NHẬT (Sửa thông tin)
    static void capNhat() {
        System.out.print("Nhập Mã SV cần sửa: ");
        String id = sc.nextLine();
        int index = -1;

        // Tìm vị trí của SV trong mảng
        for (int i = 0; i < count; i++) {
            if (list[i].id.equals(id)) {
                index = i; // Lưu lại vị trí tìm thấy
                break;
            }
        }

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên này!");
        } else {
            System.out.println("Đã tìm thấy: " + list[index].name);
            System.out.println("--- Nhập thông tin mới ---");

            System.out.print("Tên mới: ");
            String newName = sc.nextLine();

            System.out.print("Toán mới: ");
            double newToan = Double.parseDouble(sc.nextLine());

            System.out.print("Lý mới: ");
            double newLy = Double.parseDouble(sc.nextLine());

            System.out.print("Hóa mới: ");
            double newHoa = Double.parseDouble(sc.nextLine());

            // Gán dữ liệu mới vào đúng vị trí trong mảng
            list[index].name = newName;
            list[index].toan = newToan;
            list[index].ly = newLy;
            list[index].hoa = newHoa;

            System.out.println("Cập nhật thành công!");
        }
    }

    // 5. Xóa
    static void xoa() {
        System.out.print("Nhập Mã SV cần xóa: ");
        String id = sc.nextLine();
        int index = -1;

        for (int i = 0; i < count; i++) {
            if (list[i].id.equals(id)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Không tìm thấy!");
        } else {
            for (int i = index; i < count - 1; i++) {
                list[i] = list[i + 1];
            }
            count--;
            System.out.println("Đã xóa xong!");
        }
    }
}