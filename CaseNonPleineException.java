/*
 * BHARUYA Mabrok : 21202716
 * WU Mengran : 21313038
 */

 public class CaseNonPleineException extends Exception{
    public CaseNonPleineException(String message){
        super(message);
    }
    public String getMessage(){
        return "CaseNonPleineException";
    }
}