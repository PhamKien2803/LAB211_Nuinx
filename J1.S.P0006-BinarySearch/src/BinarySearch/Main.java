package BinarySearch;

/**
 * Lớp main tổ chức gọi các phương thức và dựng khung chương trình
 *
 * @version v1 20/01/2026
 * @author kienpdhe170155
 */

public class Main {

    public static void main(String[] args) {

        // Bước 1: Khởi tạo các đối tượng cần thiết
        Validate vaid = new Validate();
        BinarySearch bibObj = null;

        // Bước 2: Nhận đầu vào từ người dùng
        int size = vaid.getInput("Enter number of array: ");
        bibObj = new BinarySearch(size);

        // Bước 3: Nhập giá trị cần tìm kiếm trong mảng
        int searchValue = vaid.getInput("Enter search value: ");

        // Bước 4: Tạo mảng số nguyên ngẫu nhiên
        bibObj.randomArray();

        // Bước 5: Sắp xếp mảng theo thứ tự tăng dần
        bibObj.sort();

        // Bước 6: Hiển thị mảng đã được sắp xếp
        bibObj.display("Sorted array: ");

        // Bước 7: Thực hiện tìm kiếm nhị phân với giá trị đã nhập
        bibObj.search(searchValue);

        // Bước 8: In ra thông báo kết quả
        bibObj.printResult();

    }
}
