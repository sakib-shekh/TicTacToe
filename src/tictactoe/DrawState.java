package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.model.Player;

public class DrawState {
    public void makeMove(Game game, Player player, int row, int col)
    {
       throw new IllegalStateException("game over");
    }
    public GameStatus getStatus() { return GameStatus.DRAW; }
}
