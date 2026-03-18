public class CarMain {
    public static void main(String[] args) {
        Car myCar = new Car("X5", "BMW", 2023, 85000, "Black", 5);

        System.out.println(myCar.toString());
        myCar.sell();

        System.out.println("Model: " + myCar.getModel());
        System.out.println("Remaining Qty: " + myCar.getQuantity());

        myCar.setModel("M5");
        System.out.println("After Change: " + myCar.toString());
    }
}
