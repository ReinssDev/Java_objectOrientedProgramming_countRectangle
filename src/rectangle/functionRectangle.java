/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rectangle;

/**
 *
 * @author NCN0C
 */
public class functionRectangle {
    double width;
    double height;
    
    public functionRectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public void getArea() {
        System.out.println("Luas dari persegi panjang ini adalah : " + Math.round(width * height));
    }
    public void getPerimeter() {
        System.out.println("Luas keliling persegi panjang ini adalah : " + Math.sqrt(2 * (width + height)));
    }
}
