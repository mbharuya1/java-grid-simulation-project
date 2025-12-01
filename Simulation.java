/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */
import java.util.ArrayList;

public class Simulation {
    private final double PJOY = 0.8;
    private final double PFORCE = 0.3;
    private final int MAXVALJOY = 5000;
    private final int MAXPOINTSDEVIE = 200;
    private final String[] TYPES = {"diamant", "rubis", "opale"};
    private Agent5 a;
    private Grille g;
    private ArrayList<Contenu> tab; // à quoi ça sert ?
    public Simulation(int sizex, int sizey, int m) throws 
        CoordonneesIncorrectesException{
        g = new Grille(sizex, sizey);
        if (m > sizex*sizey) {
            System.out.println("m trop grand, on prend sizex*sizey à la place");
            m = sizex*sizey;
        }
        for (int i = 0; i < m; i++) {
            int xAlea = (int)(Math.random() * sizex);
            int yAlea = (int)(Math.random() * sizey);
            while (g.getCase(xAlea, yAlea) != null) {
                xAlea = (int)(Math.random() * sizex);
                yAlea = (int)(Math.random() * sizey);
            }
            if (Math.random() < PJOY)
                g.setCase(xAlea, yAlea, 
                    new Joyau(TYPES[(int)(Math.random() * TYPES.length)], 
                    1 + (int)Math.random() * MAXVALJOY));
            else
                g.setCase(xAlea, yAlea, 
                    new Gardien((int)(Math.random() * MAXPOINTSDEVIE)));
        }
        a = new Agent5(
            (int)Math.random() * sizex, 
            (int)Math.random() * sizey,
            g);
    }
    public void lance(int nbEtapes) throws DeplacementIncorrectException,
        CaseNonPleineException, CoordonneesIncorrectesException {
        while (nbEtapes-- > 0) {
            ArrayList<Integer> dxPossibles = new ArrayList<Integer>();
            ArrayList<Integer> dyPossibles = new ArrayList<Integer>();
            for (int dx = -1; dx <= 1; dx ++)
                for (int dy = -1; dy <= 1; dy ++)
                    if (dx * dy == 0 && !(dx == 0 && dy == 0) &&
                        g.sontValides(a.getX() + dx, a.getY() + dy)) {
                        dxPossibles.add(dx);
                        dyPossibles.add(dy);
                    }
            int choixDirection = (int)(Math.random() * dxPossibles.size());
            if (Math.random() < PFORCE)
                a.seDeplacer(a.getX() + dxPossibles.get(choixDirection),
                    a.getY() +  dyPossibles.get(choixDirection),
                    (int)(Math.random() * 90) + 10);
            else
                a.seDeplacer(a.getX() + dxPossibles.get(choixDirection),
                    a.getY() +  dyPossibles.get(choixDirection));
            g.affiche(4);
            System.out.println(a);
            System.out.println("-------------------");
        }
    }
    public String toString() {
        return g.toString() + " avec " + a.toString();
    }
}
