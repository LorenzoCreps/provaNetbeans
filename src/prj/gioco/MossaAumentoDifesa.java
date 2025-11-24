/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.gioco;

/**
 *
 * @author LORENZO.CREPALDI
 */
public class MossaAumentoDifesa extends MosseSpeciali {

    public MossaAumentoDifesa(int bonus) {
        super(bonus);
    }

    @Override
    public void applica(Personaggio p) {
        p.setDef(p.getDef() + bonus);
    }
}

