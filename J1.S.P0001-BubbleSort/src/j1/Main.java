package j1;

/**
 * Lớp main tổ chức gọi các phương thức và dựng khung chương trình
 *
 * @version v1 10/01/2026
 * @author kienpdhe170155
 */
public class Main {

    public static void main(String[] args) {

        // Bước 1: Khởi tạo các đối tượng cần thiết
        Validate validator = null;
        BubbleSort bubble = null;
        validator = new Validate();

        // Bước 2: Nhận đầu vào từ người dùng
        int size = validator.getInput("Enter number of array: ");
        bubble = new BubbleSort(size);

        // Bước 3: Tạo mảng số nguyên ngẫu nhiên
        bubble.generateRandomArray();

        // Bước 4: Hiển thị mảng ban đầu khi chưa sắp xếp
        bubble.display("Unsorted array: ");

        // Bước 5: Sắp xếp mảng sử dụng thuật toán nổi bọt
        // bubble.sort();

        // Bước 6: Hiển thị mảng sau khi đã sắp xếp
        bubble.display("Sorted array: ");

    }
}
