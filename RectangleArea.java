import java.util.Scanner;

public class RectangleArea {
    double length;
    double width;
    double area;

    public void getData() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter length: ");
        length = in.nextDouble();
        System.out.print("Enter width: ");
        width = in.nextDouble();
    }

    public void computeField() {
        area = length * width;
    }

    public void fieldDisplay() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
    }
}