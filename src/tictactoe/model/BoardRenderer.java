package tictactoe.model;

public class BoardRenderer {
    public void render(Board board) {
        System.out.println("-----------------------");
        for (int i = 0; i < board.getSize(); i++) {
            System.out.print("| ");
            for (int j = 0; j < board.getSize(); j++) {
                System.out.print(board.getCell(i, j).getSymbol().getChar());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }
}