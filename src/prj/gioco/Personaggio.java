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

    public void getPv(int pv) {
        this.pv = pv;
    }

    public void getDef(int def) {
        this.def = def;
    }

    public void getAtk(int ark) {
        this.atk = atk;
    }

    public void getRange(int range) {
        this.range = range;
    }

    public void getNome(String nome) {
        this.nome = nome;
    }

    public void getPos(Posizione pos) {
        this.pos = pos;
    }

}
