package tictactoe.model;
import tictactoe.enums.Symbol;

public class Cell {
    private Symbol symbol;

    public Cell()
    {
        this.symbol=Symbol.EMPTY;
    }
    public Symbol getSymbol()
    {
        return this.symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
    public void resetSymbol()
    {
        this.symbol=Symbol.EMPTY;
    }
}
