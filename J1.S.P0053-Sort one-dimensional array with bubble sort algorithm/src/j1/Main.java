package j1;

/**
 * Lớp Main tổ chức gọi các phương thức và dựng khung chương trình
 *
 * @version v1 27/01/2026
 * @author kienpdhe170155
 */
public class Main {

    public static void main(String[] args) {

        // Step 1: Khởi tạo đối tượng Validate để kiểm tra dữ liệu nhập
        Validate validator = new Validate();

        // Step 2: Khai báo đối tượng BubbleSort
        BubbleSort bubble = null;

        // Step 3: Biến lưu lựa chọn menu của người dùng
        int choice;

        // Step 4: Lặp menu cho đến khi người dùng chọn Exit
        do {
            // Step 5: Hiển thị menu chương trình
            System.out.println("========= Bubble Sort program =========");
            System.out.println("1. Input Element");
            System.out.println("2. Sort Ascending");
            System.out.println("3. Sort Descending");
            System.out.println("4. Exit");

            // Step 6: Nhận lựa chọn từ người dùng
            choice = validator.getInput("Please choice one option: ");

            // Step 7: Xử lý chức năng theo lựa chọn
            switch (choice) {

                // Step 8: Nhập dữ liệu cho mảng
                case 1:

                    // Step 9: Nhập kích thước mảng
                    System.out.println("----- Input Element -----");
                    System.out.println("Input Length Of Array");
                    int size = validator.getInput("Enter Number: ");
                    bubble = new BubbleSort(size);

                    // Step 10: Nhập giá trị cho từng phần tử mảng
                    bubble.inputArray();
                    break;

                // Step 11: Sắp xếp mảng theo thứ tự tăng dần
                case 2:

                    // Step 12: Kiểm tra mảng đã được khởi tạo hay chưa
                    if (bubble == null) {
                        System.out.println("Please input array first.");
                    } else {

                        // Step 13: Thực hiện sắp xếp tăng dần
                        bubble.sortAscending();

                        // Step 14: Hiển thị kết quả sắp xếp tăng dần
                        System.out.println("----- Ascending -----");
                        bubble.displayAscending();
                    }
                    break;

                // Step 15: Sắp xếp mảng theo thứ tự giảm dần
                case 3:

                    // Step 16: Kiểm tra mảng đã được khởi tạo hay chưa
                    if (bubble == null) {
                        System.out.println("Please input array first.");
                    } else {

                        // Step 17: Thực hiện sắp xếp giảm dần
                        bubble.sortDescending();

                        // Step 18: Hiển thị kết quả sắp xếp giảm dần
                        System.out.println("----- Descending -----");
                        bubble.displayDescending();
                    }
                    break;

                // Step 19: Thoát chương trình
                case 4:
                    System.out.println("Exit program.");
                    break;

                // Step 20: Thông báo khi chọn sai menu
                default:
                    System.out.println("Please choose option from 1 to 4.");
            }

            // Step 21: Kết thúc khi người dùng chọn Exit
        } while (choice != 4);
    }
}
