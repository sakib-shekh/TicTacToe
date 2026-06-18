package tictactoe;

import tictactoe.enums.GameStatus;
import tictactoe.enums.Symbol;
import tictactoe.exception.InvalidMoveException;
import tictactoe.model.Board;
import tictactoe.model.Player;
import tictactoe.strategy.ColWinningStrategy;
import tictactoe.strategy.DiagWinningStrategy;
import tictactoe.strategy.RowWinningStrategy;
import tictactoe.strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final Board board;
    private final List<Player> players;
    private int currentPlayerIndex;
    private Player winner;
    private GameState state;
    private final List<WinningStrategy> winningStrategies;

    void setWinner(Player player)
    {
        this.winner=player;
    }
    void setState(GameState gameState)
    {
        this.state=gameState;
    }
    private Game(GameBuilder builder) {

        this.board = new Board(builder.size);
        players=builder.players;
        this.currentPlayerIndex = 0;
        this.state=new InProgressState();
        this.winningStrategies = builder.winningStrategies;
    }

    public boolean checkWinner(Player player) {
        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.checkWinner(board, player.getSymbol())) {
                return true;
            }
        }
        return false;
    }
    public void switchPlayer() {
        this.currentPlayerIndex=(currentPlayerIndex+1)%(players.size());
    }
    public void makeMove(Player player,int row,int col)
    {
        state.makeMove(this,player,row,col);
    }
    public Board getBoard() { return board; }
    public Player getCurrentPlayer() { return players.get(currentPlayerIndex); }
    public Player getWinner() { return winner; }
    public GameStatus getStatus() {

        return state.getStatus();
    }

    public static class GameBuilder
    {
        private  int size;
        private  List<Player> players=new ArrayList<>();
        private  List<WinningStrategy> winningStrategies=new ArrayList<>();

        public GameBuilder setSize(int size)
        {
            this.size=size;
            return this;
        }
        public GameBuilder addPlayer(Player player)
        {
            players.add(player);
            return this;
        }
        public GameBuilder addStrategy(WinningStrategy strategy)
        {
            winningStrategies.add(strategy);
            return this;
        }
        public Game build()
        {
            // minimum viable validations
            if (size <= 0) {
                throw new IllegalStateException("Board size must be positive");
            }
            if (players == null || players.size() < 2) {
                throw new IllegalStateException("Need at least 2 players");
            }
            if (winningStrategies == null || winningStrategies.isEmpty()) {
                throw new IllegalStateException("Need at least one winning strategy");
            }
            // symbol uniqueness — two players can't have the same symbol
            long distinctSymbols = players.stream()
                    .map(Player::getSymbol)
                    .distinct()
                    .count();
            if (distinctSymbols != players.size()) {
                throw new IllegalStateException("Each player must have a unique symbol");
            }
            return new Game(this);
        }
    }
}
