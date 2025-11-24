/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.gioco;

/**
 *
 * @author LORENZO.CREPALDI
 */
public class Posizione {

    private int x;
    private int y;

    public Posizione(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int calcDistanza(Posizione pos2) {
        int dx = x - pos2.getX();
        int dy = y - pos2.getY();
        return (int) Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "Posizione{\n   x:" + x + "\n   y:" + y + "\n}";
    }

}
