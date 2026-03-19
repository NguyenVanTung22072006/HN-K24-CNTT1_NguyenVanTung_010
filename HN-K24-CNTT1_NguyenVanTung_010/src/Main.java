package src;

import src.Business.TeamBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        TeamBusiness tb = new TeamBusiness();

        int choice;
        while (true) {
            System.out.println("********************* QUẢN LÝ ĐỘI THI KÉO CO *********************");
            System.out.println("1. Hiển thị danh sách toàn bộ đội thi");
            System.out.println("2. Thêm mới đội thi");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã đội");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm kiếm sinh viên theo mã đội");
            System.out.println("6. Tìm ứng cử viên vô địch dựa trên cân nặng trung bình");
            System.out.println("7. Sắp xếp danh sách đội thi giảm dần theo cân nặng trung bình");
            System.out.println("8. Thoát lựa chọn của bạn:");
            String line = sc.nextLine();
            try {
                choice = Integer.parseInt(line.trim());
            } catch (NumberFormatException ex){
                System.out.println("Lua chon khong hop le");
                continue;
            }
            switch (choice) {
                case 1:
                    tb.showList();
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    System.out.println("Thoát Chương Trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}

