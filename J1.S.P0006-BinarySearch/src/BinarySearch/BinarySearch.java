package BinarySearch;

import java.util.Random;

/**
 * Lớp BinarySearch tạo mảng số nguyên ngẫu nhiên - Sắp
 * xếp mảng theo thứ tự tăng dần bằng thuật toán nổi bọt - Tìm kiếm nhị phân
 * 
 * @version v1 20/01/2026
 * @author kienpdhe170155
 */
public class BinarySearch {

    // Biến lưu trữ các phần tử của mảng
    private int[] array = null;

    // Biến lưu vị trí của phần tử được tìm thấy
    private int key;

    // Biến lưu giá trị người dùng nhập để tìm kiếm
    private int searchValue;

    /**
     * Hàm khởi tạo lớp BinarySearch
     * Khởi tạo mảng với kích thước cho trước và thực hiện tìm kiếm với giá trị mặc
     * định (0)
     *
     * @param size Kích thước của mảng
     */

    public BinarySearch(int size) {
        this.array = new int[size];
        this.key = binarySearch(key);
    }

    /**
     * Hàm thực hiện tìm kiếm nhị phân với giá trị truyền vào.
     * Lưu lại giá trị cần tìm và kết quả (vị trí) tìm được vào biến instance.
     *
     * @param value Giá trị cần tìm kiếm trong mảng
     */

    public void search(int value) {
        this.searchValue = value;
        this.key = binarySearch(value);
    }

    /**
     * Tạo mảng số nguyên ngẫu nhiên trong khoảng từ 0 đến 9.
     *
     * @param size Số lượng phần tử của mảng
     */
    public void randomArray() {
        Random rand = new Random();

        // Lặp để gán giá trị ngẫu nhiên cho từng phần tử trong mảng
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(10);
        }
    }

    /**
     * Sắp xếp mảng theo thuật toán nổi bọt theo thứ tự tăng dần.
     */
    public void sort() {
        // Biến kiểm tra trạng thái hoán đổi
        boolean swap;

        // Lặp toàn bộ mảng nhiều lần để kiểm tra xem còn phần tử nào cần sắp xếp không
        for (int i = 0; i < array.length - 1; i++) {
            swap = false;

            // Mỗi lượt sẽ tìm phần tử lớn nhất còn lại và đẩy về cuối mảng
            for (int j = 0; j < array.length - i - 1; j++) {

                // Nếu hai phần tử liền kề sai thứ tự thì hoán đổi
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    // Đánh dấu đã xảy ra hoán đổi
                    swap = true;
                }
            }

            // Nếu không còn hoán đổi nào thì mảng đã sắp xếp xong
            if (!swap) {
                break;
            }
        }
    }

    /**
     * Tìm kiếm nhị phân trên mảng đã sắp xếp.
     *
     * @param value Giá trị cần tìm
     * @return Chỉ số (index) nếu tìm thấy, ngược lại trả về -1
     */
    private int binarySearch(int value) {

        // Biến left: bắt đầu từ đầu mảng
        // Biến right: bắt đầu từ cuối mảng
        int left = 0, right = array.length - 1;

        // Lặp khi phạm vi tìm kiếm còn hợp lệ (left nhỏ hơn right)
        while (left <= right) {

            // Tính chỉ số giữa của đoạn đang xét
            int mid = (left + right) / 2;

            // Nếu phần tử giữa lớn hơn value → tìm bên trái
            if (array[mid] > value) {
                right = mid - 1;

                // Nếu phần tử giữa nhỏ hơn value → tìm bên phải 
            } else if (array[mid] < value) {
                left = mid + 1;

                // Nếu bằng nhau → trả về vị trí tìm thấy
            } else {
                return mid;
            }
        }

        // Nếu không tìm thấy → trả về -1
        return -1;
    }

    /**
     * In mảng ra màn hình kèm theo thông báo.
     *
     * @param msg Chuỗi thông báo in trước mảng
     */

    public void display(String msg) {
        System.out.println(msg + java.util.Arrays.toString(array));
    }

    /**
     * In ra thông báo kết quả tìm kiếm.
     *
     */

    public void printResult() {
        if (key != -1) {
            System.out.println("Found " + searchValue + " at index " + key);
        } else {
            System.out.println(searchValue + " not found in array ");
        }
    }
}
