/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rectangle;

/**
 *
 * @author NCN0C
 */
public class main {
    public static void main(String[] args) {
        functionRectangle hitungLuas = new functionRectangle(15.0, 20.0);
        functionRectangle hitungKeliling = new functionRectangle(20.0, 30.0);
        hitungLuas.getArea();
        hitungKeliling.getPerimeter();
    }
}
