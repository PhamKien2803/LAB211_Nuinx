package controller;

import model.Car;
import model.Color;
import model.Day;

public class ManageCar {

    public Car checkCar(Car car, Color color, Day day, String price)
            throws Exception {

        // Kiểm tra xe có tồn tại trong showroom hay không
        // Nếu car = null nghĩa là tên xe nhập không nằm trong enum Car
        if (car == null)
            throw new Exception("Car break");

        int p;

        // Kiểm tra price có phải là số hay không
        // Nếu không parse được sang int thì báo lỗi
        try {
            p = Integer.parseInt(price);
        } catch (Exception e) {
            throw new Exception("Price is digit");
        }

        // Kiểm tra giá xe phải lớn hơn 0
        if (p <= 0)
            throw new Exception("Price greater than zero");

        // Kiểm tra màu xe có hợp lệ với loại xe đó không
        // Nếu không phải "no color" và không nằm trong danh sách màu của xe
        if (color != Color.NOCOLOR && !car.getColors().contains(color))
            throw new Exception("Color Car does not exist");

        // Kiểm tra xe có được bán trong ngày đó hay không
        if (!car.getDaySells().contains(day))
            throw new Exception("Car can't sell today");

        // Kiểm tra giá có nằm trong danh sách giá của xe trong showroom hay không
        // Nếu không thì xe không đúng cấu hình (car break)
        if (!car.getPrices().contains(p))
            throw new Exception("Car break");

        // Nếu khách chọn "no color" (xe chưa sơn)
        // thì được giảm 100$
        if (color == Color.NOCOLOR)
            p -= 100;

        // Nếu tất cả điều kiện đều hợp lệ thì trả về xe
        return car;
    }
}