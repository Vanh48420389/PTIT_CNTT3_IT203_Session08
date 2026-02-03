import java.util.Scanner;

public class ThucHanh {

    static class Student {
        String id;
        String name;
        double score;

        public Student(String id, String name, double score){
            this.id = id;
            this.name = name;
            this.score = score;
        }

        public String getRank(){

            if(this.score >= 8){
                return "Gioi";
            }
            if (this.score >= 6.5){
                return "Kha";
            }
            if (this.score >= 5.0){
                return "Trung Binh";
            }
            return "Yeu";
        }

        public String toString() {
            return String.format("ID: %s | Ten: %s | Diem: %-5.0f | Loai: %s",id, name, score, getRank());
        }
    }

    static Student[] list = new Student[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ SV ===");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm theo học lực");
            System.out.println("4. Sắp xếp theo điểm giảm dần");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) { choice = 0; }

            switch (choice) {
                case 1:
                    add();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScore();
                    break;
                case 5:
                    System.out.println("Thoát Chương Trình");
                    return;
                default:
                    System.out.println("Chọn sai, nhập lại:");
            }
        }
    }

    public static void add(){
        String regex = "SV[0-9]{3}";
        System.out.print("Nhap ma sinh vien: ");
        String id = sc.nextLine();
        if (!id.matches(regex)) {
            System.out.println("Loi ma sinh vien");
        }

        System.out.print("Nhap ten: ");
        String name = sc.nextLine();
        System.out.print("Nhap diem trung binh: ");

        double score = Double.parseDouble(sc.nextLine());
        list[count] = new Student(id, name, score);
        count++;
        System.out.println(" Them Thanh cong");
    }

    public static void display(){

        System.out.println("--- Danh Sách ---");
        for (int i = 0; i < count; i ++){
            System.out.println(list[i].toString());
        }
    }

    public static void searchByRank() {
        System.out.print("Nhap hoc luc cam tim (Gioi/Kha/Trung Binh/Yeu): ");
        String rank = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (list[i].getRank().equalsIgnoreCase(rank)) {
                System.out.println(list[i].toString());
                found = true;
            }
        }
        if (!found) System.out.println("Khong tim thay sinh vien nao");
    }

    public static void sortByScore() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (list[i].score < list[j].score) {
                    Student temp = list[i];
                    list[i] = list[j];
                    list[j] = temp;
                }
            }
        }
    }
}