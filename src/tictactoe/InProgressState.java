package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.exception.InvalidMoveException;
import tictactoe.model.Player;

public class InProgressState implements GameState {
    public void makeMove(Game game, Player player, int row, int col)
    {
        if (game.getCurrentPlayer() != player) {
            throw new InvalidMoveException("Not your turn!");
        }

        // Place the piece on the board
        game.getBoard().placeSymbol(row, col, player.getSymbol());

        // Check for a winner or a draw
        boolean isWin=game.checkWinner(player);
        if(isWin)
        {
            game.setWinner(player);
            game.setState(new WinState());
            return;
        }
        game.switchPlayer();
        if(game.getBoard().isFull())
        {
            game.setState((GameState) new DrawState());
        }

    }
    public GameStatus getStatus() { return GameStatus.IN_PROGRESS; }
}
