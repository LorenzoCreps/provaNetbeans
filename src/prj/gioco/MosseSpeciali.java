/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.gioco;

/**
 *
 * @author LORENZO.CREPALDI
 */
public abstract class MosseSpeciali {

    protected int bonus; //visualizzabili solo nelle altre sottoclassi

    public MosseSpeciali(int bonus) {
        this.bonus = bonus;
    }

    public int getBonus() {
        return bonus;
    }

    public abstract void applica(Personaggio p); //metodo senza corpo che va definito perforza nelle sottoclassi
}

