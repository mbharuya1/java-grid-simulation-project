/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

public class Joyau extends Contenu {
    private String type;
    private int valeur;
    public Joyau (String type, int valeur){
        super(type, 1);
        this.valeur = valeur;
    }
    public String getType() {
        return type;
    }
    public int getValeur() {
        return valeur;
    }
    public String toString() {
        return "Joyau : " + super.toString();
    }
}
