package org.example;

// File: Garage.java (ไฟล์สำหรับรันโปรแกรม)
public class Garage {
    public static void main(String[] args) {
        // สร้าง Object 'myCar1' จาก Class 'Car'
        Car myCar1 = new Car();

        // กำหนดค่าให้กับ Fields ของ myCar1
        myCar1.brand = "Toyota";
        myCar1.color = "Red";

        // สร้าง Object 'myCar2' จาก Class 'Car'
        Car myCar2 = new Car();
        myCar2.brand = "Honda";
        myCar2.color = "Black";

        // เรียกใช้งาน Methods ของแต่ละ Object
        myCar1.displayInfo(); // Output: Brand: Toyota, Color: Red
        myCar2.displayInfo(); // Output: Brand: Honda, Color: Black

        myCar1.startEngine(); // Output: Engine started!
    }
}