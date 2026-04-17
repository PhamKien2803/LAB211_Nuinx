package view;

import controller.ManageCar;
import model.Car;
import model.Color;
import model.Day;

public class Main {

    public static void main(String[] args) {

        ManageCar manage = new ManageCar();

        System.out.println("========= Showroom car program =========");
        System.out.println("Input information of Car");
        String name = CarInput.input("Name: ");
        String color = CarInput.input("Color: ");
        String price = CarInput.input("Price: ");
        String day = CarInput.input("Today: ");

        Car car = Car.getCar(name);
        Color c = Color.getColor(color);
        Day d = Day.getDay(day);

        try {

            manage.checkCar(car, c, d, price);

            System.out.println("Sell Car");

        } catch (Exception e) {

            System.out.println("Can't sell Car");
            System.out.println(e.getMessage());
        }
    }
}