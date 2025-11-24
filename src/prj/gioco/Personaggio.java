/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.gioco;

/**
 *
 * @author LORENZO.CREPALDI
 */
public class Personaggio {

    private int range;
    private int def;
    private int atk;
    private int pv;
    private String nome;
    private Posizione pos;

    public Personaggio(int range, int def, int atk, String nome, Posizione pos) {
        this.atk = atk;
        this.def = def;
        this.nome = nome;
        this.pos = pos;
        this.range = range;
    }

    public int getPv() {
        return pv;
    }

    public int getDef() {
        return def;
    }

    public int getAtk() {
        return atk;
    }

    public int getRange() {
        return range;
    }

    public String getNome() {
        return nome;
    }

    public Posizione getPos() {
        return pos;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public void setAtk(int ark) {
        this.atk = atk;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPos(Posizione pos) {
        this.pos = pos;
    }

    private boolean isMorto() {
        boolean ris = false;
        if (pv <= 0) {
            ris = true;
        }
        return ris;
    }

    public void prendiDanno(int atk) {
        if (!isMorto()) {
            int danno = atk - (def * atk / 100);
            if (danno > 0) {
                pv -= danno;
            }
        } else {
            pv = 0;
        }
    }

    @Override
    public String toString() {
        return "Personaggio{\n  range:" + range
                + "\n   atk:" + atk + "\n   def:" + def + "\n   pv:"
                + pv + "\n  nome:" + nome + "\n pos:"
                + pos.toString() + "\n}";
    }
}
