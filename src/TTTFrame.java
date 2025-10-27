import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TTTFrame extends JFrame {
    private Game game;
    private TTTTileButton[][] buttons;

    public TTTFrame(Game game) {
        this.game = game;
        buttons = new TTTTileButton[3][3];
        initUI();
    }

    private void initUI() {
        setTitle("OOP Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,3));

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TTTTileButton btn = new TTTTileButton(r, c);
                btn.addActionListener(new TileButtonListener());
                buttons[r][c] = btn;
                add(btn);
            }
        }

        setSize(400,400);
        setVisible(true);
    }

    private class TileButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            TTTTileButton btn = (TTTTileButton) e.getSource();
            if (game.makeMove(btn.getRow(), btn.getCol())) {
                btn.setText(game.getCurrentPlayer().getSymbol());
            }
        }
    }
}
