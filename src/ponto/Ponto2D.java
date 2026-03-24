/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ponto;

/**
 *
 * @author aluno
 */
public class Ponto2D implements Objeto2D{
    private double x;
    private double y;

    public Ponto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Ponto2D{" + "x=" + x + ", y=" + y + '}';
    }

    @Override
    public void moveX(double dX) {
        this.x += dX;
    }

    @Override
    public void moveY(double dY) {
        this.y += dY;
    }

    @Override
    public void moveXY(double dX, double dY) {
        this.x += dX;
        this.y += dY;
    }
    
    
}
