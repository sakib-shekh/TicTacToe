package tictactoe.exception;

public class InvalidMoveException extends RuntimeException{

    public InvalidMoveException(String Message){
        super(Message);
    }
}
