import javax.swing.JOptionPane;

public class Game {
    private TTTBoard board;
    private Player player1, player2;
    private Player currentPlayer;

    public Game(Player p1, Player p2) {
        board = new TTTBoard();
        player1 = p1;
        player2 = p2;
        currentPlayer = player1;
    }

    public TTTBoard getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void switchTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public boolean makeMove(int row, int col) {
        boolean success = board.makeMove(row, col, currentPlayer.getSymbol());
        if (!success) return false;

        if (board.isWin(currentPlayer.getSymbol())) {
            JOptionPane.showMessageDialog(null, currentPlayer.getName() + " wins!");
            board.resetBoard();
        } else if (board.isTie()) {
            JOptionPane.showMessageDialog(null, "It's a tie!");
            board.resetBoard();
        } else {
            switchTurn();
        }
        return true;
    }
}
