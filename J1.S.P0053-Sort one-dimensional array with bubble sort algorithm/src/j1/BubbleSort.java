package j1;

/**
 * Lớp BubbleSort cung cấp các phương thức để:
 * Sắp xếp mảng theo thuật toán nổi bọt (bubble sort) - In mảng ra màn hình
 *
 * @version v1 27/01/2026
 * @author kienpdhe170155
 */
public class BubbleSort {

    // Khai báo obj
    Validate validator = new Validate();

    // Biến lưu trữ các phần tử của mảng
    private int[] array = null;

    /**
     * Khởi tạo đối tượng BubbleSort với mảng có kích thước size.
     * Mục đích: Chuẩn bị mảng để thực hiện sắp xếp
     * và hiển thị.
     * 
     * @param size Số lượng phần tử của mảng cần sắp xếp
     */
    public BubbleSort(int size) {
        this.array = new int[size];
    }

    /**
     * Hàm thực hiện việc nhập thông tin cho mảng
     *
     */
    public void inputArray() {

        // Duyệt từng vị trí trong mảng để nhập giá trị cho từng phần tử
        for (int i = 0; i < array.length; i++) {
            array[i] = validator.getInput("Enter Number " + (i + 1) + ": ");
        }
    }

    /**
     * Sắp xếp mảng theo thuật toán nổi bọt (bubble sort) theo thứ tự tăng dần.
     *
     */
    public void sortAscending() {

        // Lặp nhiều lượt để đảm bảo mảng được sắp xếp hoàn toàn nếu còn phần tử sai vị
        // trí
        for (int i = 0; i < array.length - 1; i++) {

            // Mỗi lượt sẽ tìm phần tử lớn nhất còn lại và đẩy về cuối mảng
            for (int j = 0; j < array.length - i - 1; j++) {

                // Nếu phần tử đứng trước lớn hơn phần tử đứng sau thì hoán đổi để đẩy giá trị
                // lớn về cuối mảng
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Sắp xếp mảng theo thuật toán nổi bọt (bubble sort) theo thứ tự giảm dần.
     *
     */
    public void sortDescending() {

        // Lặp nhiều lượt để đảm bảo mảng được sắp xếp hoàn toàn nếu còn phần tử sai vị
        // trí
        for (int i = 0; i < array.length - 1; i++) {

            // Mỗi lượt sẽ tìm phần tử lớn nhất còn lại và đẩy về cuối mảng
            for (int j = 0; j < array.length - i - 1; j++) {

                // Nếu phần tử đứng trước nhỏ hơn phần tử đứng sau thì hoán đổi để đẩy giá trị
                // nhỏ về cuối mảng
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    // Hai hàm chỉ khác nhau ở điều kiện so sánh khi hoán đổi phần tử; bản chất
    // thuật toán
    // Bubble Sort và số vòng lặp là giống nhau, chỉ thay đổi chiều sắp xếp.

    /**
     * Hiển thị mảng theo chiều tăng dần (->)
     */
    public void displayAscending() {

        // Duyệt lần lượt các phần tử trong mảng để in ra theo thứ tự tăng dần
        for (int i = 0; i < array.length; i++) {
            System.out.print("[" + array[i] + "]");

            // Chỉ in mũi tên "->" giữa các phần tử, không in sau phần tử cuối
            if (i < array.length - 1) {
                System.out.print("->");
            }
        }
        System.out.println();
    }

    /**
     * Hiển thị mảng theo chiều giảm dần (<-)
     */
    public void displayDescending() {

        // Duyệt lần lượt các phần tử trong mảng để in ra theo thứ tự giảm dần
        for (int i = 0; i < array.length; i++) {
            System.out.print("[" + array[i] + "]");

            // Chỉ in mũi tên "<-" giữa các phần tử, không in sau phần tử cuối
            if (i < array.length - 1) {
                System.out.print("<-");
            }
        }
        System.out.println();
    }
}
