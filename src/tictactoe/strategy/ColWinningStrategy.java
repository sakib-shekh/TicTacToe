package tictactoe.strategy;

import tictactoe.enums.Symbol;
import tictactoe.model.Board;
import tictactoe.model.Player;

public class ColWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Symbol symbol) {

            for(int col=0;col<board.getSize();col++)
        {
            boolean colWin=true;
            for(int row=0;row<board.getSize();row++ )
            {
                if(board.getCell(row,col).getSymbol()!=symbol )
                {
                    colWin=false;
                    break;
                }
            }
            if(colWin)
                return true;
        }
        return false;
    }
}
