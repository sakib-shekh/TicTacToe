package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.model.Player;

public interface GameState {
    public void makeMove(Game game, Player player, int row, int col);
    public GameStatus getStatus();
}
