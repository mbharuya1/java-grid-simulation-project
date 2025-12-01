/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

public class DeplacementIncorrectException extends Exception{
    public DeplacementIncorrectException(String message){
        super(message);
    }
    public String getMessage(){
        return "DeplacementIncorrectException";
    }
}

