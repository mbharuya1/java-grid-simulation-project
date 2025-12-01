/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

 public class CoordonneesIncorrectesException extends Exception{
    public CoordonneesIncorrectesException(String message){
        super(message);
    }
    public String getMessage(){
        return "CoordonneesIncorrectesException";
    }
}