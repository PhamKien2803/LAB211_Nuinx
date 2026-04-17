package LinearSearch;

/**
 * Lớp main tổ chức gọi các phương thức và dựng khung chương trình
 *
 * @version v1 24/01/2026
 * @author kienpdhe170155
 */

public class Main {
    public static void main(String[] args) {

        // Step 1: Tạo đối tượng Validate để xử lý nhập liệu
        Validate valid = new Validate();

        // Step 2: Khởi tạo biến LinearSearch
        LinearSearch linear = null;

        // Step 3: Nhập kích thước mảng từ người dùng và validate
        int size = valid.getInput("Enter number of array: ");
        linear = new LinearSearch(size);

        // Step 4: Sinh mảng số nguyên ngẫu nhiên
        linear.randomNumber();

        // Step 5: Nhập giá trị cần tìm kiếm trong mảng
        int searchValue = valid.getInput("Enter search value: ");

        // Step 6: Hiển thị mảng
        linear.display("The array: ");

        // Step 7: Thực hiện tìm kiếm tuyến tính với giá trị đã nhập
        int index = linear.linearSearch(searchValue);

        // Step 8: In kết quả tìm kiếm ra màn hình
        linear.printResult(searchValue, index);
    }
}
