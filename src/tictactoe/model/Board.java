package tictactoe.model;

import tictactoe.enums.Symbol;
import tictactoe.exception.InvalidMoveException;

public class Board {
    private final int size;
    private final Cell[][] board;
    private int movesCount;

    public Board(int N)
    {
        this.size=N;
        this.board=new Cell[N][N];
        movesCount=0;
        initializeBoard();
    }
    public void initializeBoard()
    {
        for(int i=0;i<this.size;i++)
        {
            for(int j=0;j<this.size;j++)
            {
                board[i][j]=new Cell();
            }
        }
    }
    public boolean placeSymbol(int row,int col, Symbol symbol)
    {
        if(row<0 || row>=size || col<0 || col>=size)
        {
            throw new InvalidMoveException("Invalid positions: out of bounds.");
        }
        if(board[row][col].getSymbol() != Symbol.EMPTY)
        {
            throw new InvalidMoveException("Invalid position: cell is already occupied.");
        }
        board[row][col].setSymbol(symbol,row,col);
        movesCount++;
        return true;
    }
    public Cell getCell(int row,int col)
    {
        if(row<0 || row>=size || col<0 || col>=size)
        {
            return null;
        }
        return board[row][col];
    }
    public boolean reset(int row,int col)
    {
        if(row<0 || row>=size || col<0 || col>=size)
        {
            throw new InvalidMoveException("Invalid Input: out of bounds.");
        }
        board[row][col].resetSymbol();
        movesCount--;
        return true;
    }
    public boolean isFull()
    {
        return size*size == movesCount;
    }

    public int getSize()
    {
        return size;
    }
    public int getMovesCount()
    {
        return movesCount;
    }
}

