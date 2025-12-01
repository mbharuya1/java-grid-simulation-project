/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

public class Gardien extends Contenu {
    private int pointDeVie;
    public Gardien (int pointDeVie){
        super("gardien", 1);
        this.pointDeVie = pointDeVie;
    }
    public int getPointDeVie() {
        return pointDeVie;
    }
    public void baissePointDeVie(int f) {
        pointDeVie -= f;
    }
    public String toString() {
        return "Gardien : " + super.toString();
    }
}
