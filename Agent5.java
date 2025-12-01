/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

import java.util.ArrayList;

public class Agent5 {
    private int x;
    private int y;
    private ArrayList<Joyau> sac = new ArrayList<Joyau>();
    private Grille g;

    public Agent5(int x, int y, Grille g) {
        this.x = x;
        this.y = y;
        this.g = g;
    }

    public String toString() {
        return "Agent5 à (" + x + ", " + y + ")";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    private void ramasse() throws CaseNonPleineException,
            CoordonneesIncorrectesException {
        Joyau j = (Joyau) (g.getCase(x, y));
        sac.add(j);
        g.videCase(x, y);
    }

    public void combattre(int f) throws CaseNonPleineException,
            CoordonneesIncorrectesException {
        Gardien gar = (Gardien) (g.getCase(x, y));
        if (gar.getPointDeVie() <= f) {
            g.videCase(x, y);
        } else {
            sac = new ArrayList<Joyau>();
            gar.baissePointDeVie(f);
        }
    }

    public void seDeplacer(int xnew, int ynew) throws DeplacementIncorrectException, CaseNonPleineException,
            CoordonneesIncorrectesException {
        seDeplacer(xnew, ynew, 0);
    }

    public void seDeplacer(int xnew, int ynew, int f) throws DeplacementIncorrectException, CaseNonPleineException,
            CoordonneesIncorrectesException {
        if (!g.sontValides(xnew, ynew))
            throw new DeplacementIncorrectException("coordonnees (" +
                    xnew + ", " + ynew + ") incorrectes !");
        x = xnew;
        y = ynew;
        Contenu c = g.getCase(xnew, ynew);
        if (c != null) {
            if (c instanceof Joyau)
                ramasse();
            else if (c instanceof Gardien)
                combattre(f);
        }
    }

    public int fortune() {
        int ret = 0;
        for (Joyau j : sac) {
            ret += j.getValeur();
        }
        return ret;
    }

    public ArrayList<Joyau> contenuSac() {
        return new ArrayList<Joyau>(sac);
    }
}
