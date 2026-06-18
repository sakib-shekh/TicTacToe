package tictactoe.strategy;

import tictactoe.enums.Symbol;
import tictactoe.model.Board;
import tictactoe.model.Player;

public interface WinningStrategy {
    boolean checkWinner(Board board, Symbol symbol);
}
