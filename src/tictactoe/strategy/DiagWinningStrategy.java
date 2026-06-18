package tictactoe.strategy;

import tictactoe.model.Board;
import tictactoe.model.Player;
import tictactoe.enums.Symbol;

public class DiagWinningStrategy implements WinningStrategy {
    public boolean checkWinner(Board board, Symbol symbol) {
        int n = board.getSize();

        // main diagonal
        boolean mainDiag = true;
        for (int i = 0; i < n; i++) {
            if (board.getCell(i, i).getSymbol() != symbol) {
                mainDiag = false;
                break;
            }
        }
        if (mainDiag) return true;

        // anti-diagonal
        boolean antiDiag = true;
        for (int i = 0; i < n; i++) {
            if (board.getCell(i, n - 1 - i).getSymbol() != symbol) {
                antiDiag = false;
                break;
            }
        }
        return antiDiag;

    }
}
