package tictactoe.strategy;

import tictactoe.enums.Symbol;
import tictactoe.model.Board;
import tictactoe.model.Player;

public class RowWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Symbol symbol) {
        for(int row=0;row<board.getSize();row++ )
        {
            boolean rowWin=true;
            for(int col=0;col<board.getSize();col++)
            {
                if(board.getCell(row,col).getSymbol()!=symbol )
                {
                    rowWin=false;
                    break;
                }
            }
            if(rowWin)
                return true;
        }
        return false;
    }
}
