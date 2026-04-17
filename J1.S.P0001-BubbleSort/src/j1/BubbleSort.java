package j1;

import java.util.Random;

/**
 * Lớp BubbleSort cung cấp các phương thức để: - Tạo mảng số nguyên ngẫu nhiên -
 * Sắp xếp mảng theo thuật toán nổi bọt (bubble sort) - In mảng ra màn hình
 *
 * @version v1 10/01/2026
 * @author kienpdhe170155
 */
public class BubbleSort {

    // Biến lưu trữ các phần tử của mảng
    private int[] array = null;

    /**
     * Khởi tạo đối tượng BubbleSort với mảng có kích thước size.
     * Mục đích: Chuẩn bị mảng để thực hiện các thao tác sinh số ngẫu nhiên, sắp xếp
     * và hiển thị.
     * 
     * @param size Số lượng phần tử của mảng cần sắp xếp
     */
    public BubbleSort(int size) {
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
     * Sắp xếp mảng theo thuật toán nổi bọt (bubble sort) theo thứ tự tăng dần.
     *
     */
    public void sort() {
        // Biến kiểm tra trạng thái hoán đổi
        boolean swap;

        // Lặp nhiều lượt để đảm bảo mảng được sắp xếp hoàn toàn nếu còn phần tử sai vị
        // trí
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
     * In mảng ra màn hình kèm theo thông báo.
     *
     * @param msg Chuỗi thông báo in trước mảng
     */
    public void display(String msg) {
        System.out.println(msg + java.util.Arrays.toString(array));
    }

}
