package LinearSearch;

import java.util.Random;

/**
 * Thực hiện tìm kiếm tuyến tính (Linear Search) trong một mảng số nguyên.
 * 
 * @version v1 24/01/2026
 * @author kienpdhe170155
 */
public class LinearSearch {

    // Biến lưu trữ các phần tử của mảng
    private int[] array = null;

    /**
     * Khởi tạo đối tượng LinearSearch với mảng có kích thước size.
     * Mục đích: Chuẩn bị mảng để thực hiện các thao tác sinh số ngẫu nhiên và hiển
     * thị.
     * 
     * @param size Số lượng phần tử của mảng cần sắp xếp
     */

    public LinearSearch(int size) {
        this.array = new int[size];
    }

    /**
     * Tạo mảng số nguyên ngẫu nhiên trong khoảng từ 0 đến 9.
     *
     * @return Mảng gồm các số nguyên ngẫu nhiên
     */
    public void randomNumber() {
        Random rand = new Random();

        // Gán giá trị ngẫu nhiên cho từng phần tử trong mảng
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(10);
        }
    }

    /**
     * Tìm kiếm tuyến tính: duyệt từng phần tử để tìm vị trí của giá trị cần tìm.
     *
     * @param value Giá trị cần tìm trong mảng
     * @return Vị trí đầu tiên tìm thấy, nếu không thì trả về -1
     */

    public int linearSearch(int value) {

        // Duyệt mảng từ phần tử đầu tiên đến phần tử cuối cùng
        for (int i = 0; i < array.length; i++) {

            // Kiểm tra nếu phần tử hiện tại bằng với giá trị cần tìm
            if (array[i] == value) {

                // Trả về vị t rí nếu tìm thấy
                return i;
            }
        }

        // Trả về -1 nếu không tìm thấy
        return -1;
    }

    /**
     * Hiển thị mảng ra màn hình với thông báo đi kèm.
     *
     * @param msg Chuỗi thông báo hiển thị trước mảng
     */

    public void display(String msg) {
        System.out.println(msg + java.util.Arrays.toString(array));
    }

    /**
     * /**
     * In kết quả tìm kiếm ra màn hình.
     *
     * @param value Giá trị cần tìm kiếm trong mảng
     * @param index Vị trí của giá trị trong mảng (nếu không tìm thấy thì là -1)
     */
    public void printResult(int value, int index) {
        if (index != -1) {
            System.out.println("Found " + value + " at index " + index);
        } else {
            System.out.println(value + " not found in array.");
        }
    }
}
