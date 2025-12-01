/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 * Mettre le nom de ficher(optionnel) en argument
 */
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class TestSimulation {
    public static void main(String[] args) 
        throws CoordonneesIncorrectesException, DeplacementIncorrectException,
            CaseNonPleineException, FileNotFoundException{
        if (args.length > 0) {
            System.setOut(new PrintStream(new BufferedOutputStream(new FileOutputStream(args[0])), true));
            System.out.println("BHARUYA Mabrok / WU Mengran [Groupe 5] ");
        }
        Simulation s = new Simulation(5, 5, 10); // comment obtenir les infos sur une étape ?
        s.lance(5);
    }
}
