/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prj.gioco;
import java.util.*;
/**
 *
 * @author LORENZO.CREPALDI
 */
public class PrjGioco {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Posizione p1 = new Posizione(2, 3);
        Posizione p2 = new Posizione(6, 6);
        System.out.println(p1.calcDistanza(p2));
        System.out.println(p1.toString());
    }
    
}
