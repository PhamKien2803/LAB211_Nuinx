package j1;

import java.util.Random;

/**
 * Lớp QuickSort cung cấp các phương thức để: - Tạo mảng số nguyên ngẫu nhiên -
 * Sắp xếp mảng theo thuật toán QuickSort - In mảng ra màn hình
 *
 * @version v1 14/01/2026
 * @author kienpdhe170155
 */
public class QuickSort {

    // Biến lưu trữ các phần tử của mảng
    private int[] array = null;

    /**
     * Khởi tạo đối tượng QuickSort với mảng có kích thước size.
     * Mục đích: Chuẩn bị mảng để thực hiện các thao tác sinh số ngẫu nhiên, sắp xếp
     * và hiển thị.
     * 
     * @param size Số lượng phần tử của mảng cần sắp xếp
     */
    public QuickSort(int size) {
        this.array = new int[size];
    }

    /**
     * Tạo mảng số nguyên ngẫu nhiên trong khoảng từ 0 đến 9.
     *
     * @return Mảng gồm các số nguyên ngẫu nhiên
     */
    public void generateRandomArray() {
        Random rand = new Random();
        // Gán giá trị ngẫu nhiên cho từng phần tử trong mảng
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(10);
        }
    }

    /**
     * Hàm gọi QuickSort sắp xếp toàn bộ mảng từ 0 đến array.length - 1
     */
    public void sort() {
        quickSort(0, array.length - 1);
    }

    /**
     * Hàm sắp xếp quick sort bằng đệ quy (chia để trị)
     *
     * @param left  chỉ số bắt đầu từ bên trái
     * @param right chỉ số kết thúc từ bên phải
     */
    private void quickSort(int left, int right) {

        // Biến i để xác định vị trí duyệt từ trái sang phải
        int i = left;

        // Biến j để xác định vị trí duyệt từ phải sang trái
        int j = right;

        // Biến pivot để làm ranh giới phân loại mảng ở giữa
        int pivot = array[(left + right) / 2];

        // Mục đích khi dùng while là để lướt qua các phần tử đã đúng vị trí và dừng lại
        // chính xác tại các phần tử đang đứng sai phía so với pivot để tiến hành xử lý.

        // Lặp kiểm tra cho đến khi mọi phần tử đều được phân vùng về đúng 2 phía của
        // pivot
        while (i <= j) {

            // Lặp kiểm tra những phần tử bên trái pivot đã đúng vị trí
            while (array[i] < pivot) {
                i++;
            }

            // Lặp kiểm tra những phần tử bên phải pivot đã đúng vị trí
            while (array[j] > pivot) {
                j--;
            }

            // Nếu tìm thấy một cặp phần tử cùng nằm sai phía so với pivot thì hoán đổi để
            // sắp xếp
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;

                // Sau khi đổi chỗ, thu hẹp phạm vi quét để tiếp tục kiểm tra các phần tử còn
                // lại
                i++;
                j--;
            }
        }

        // Nếu mảng con bên trái pivot còn nhiều hơn 1 phần tử, tiếp tục phần vùng mảng
        if (left < j) {
            quickSort(left, j);
        }

        // Nếu mảng con bên phải pivot còn nhiều hơn 1 phần tử, tiếp tục phần vùng mảng
        if (i < right) {
            quickSort(i, right);
        }
    }

    /**
     * In mảng ra màn hình kèm theo thông báo.
     *
     * @param msg Chuỗi thông báo in trước mảng
     */
    public void display(String msg) {
        System.out.println(msg + java.util.Arrays.toString(array));
    }

}
