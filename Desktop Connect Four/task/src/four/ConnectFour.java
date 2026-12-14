package four;

import javax.swing.*;
import java.awt.*;

public class ConnectFour extends JFrame {
    private boolean isPlayer1Turn;
    private final Cell[][] board;

    public ConnectFour() {
        isPlayer1Turn = true;
        board = new Cell[6][7];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 10));
        setSize(1000, 1000);
        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );

        setLocationRelativeTo(null);
        setBackground(new Color(242, 246, 204));
        setTitle("Connect Four");

        add(setupGameBoard(), BorderLayout.CENTER);
        add(setupResetPanel(), BorderLayout.SOUTH);
        setVisible(true);
    }

    public JPanel setupGameBoard() {
        JPanel boardPanel = new JPanel(new GridLayout(6, 7, 5, 5));

        for (int i = 6; i > 0; i--) {
            for (int j = 'A'; j < 'H'; j++) {
                Cell cell = new Cell(" ");
                cell.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 75));

                cell.setBorderPainted(false);
                cell.setName("Button" + (char) j + i);
                cell.setFocusPainted(false);

                cell.setBackground(new Color(165, 214, 125));

                int[] boardCoords = Utilities.getBoardCoords(i, j);
                board[boardCoords[0]][boardCoords[1]] = cell;

                cell.addActionListener(e -> {
                    int row = Utilities.getFreeCellInColumn(boardCoords[1], board);
                    int col = boardCoords[1];

                    if (row == -1)
                        return;

                    Cell freeCell = board[row][col];

                    if (isPlayer1Turn) {
                        freeCell.setText(Utilities.PLAYER1MARKER);
                    } else {
                        freeCell.setText(Utilities.PLAYER2MARKER);
                    }

                    if (Utilities.isGameOver(row, col, board, isPlayer1Turn ?
                            Utilities.PLAYER1MARKER : Utilities.PLAYER2MARKER))
                        disableCells();

                    isPlayer1Turn = !isPlayer1Turn;
                });

                boardPanel.add(cell);
            }
        }

        return boardPanel;
    }

    public JPanel setupResetPanel() {
        JPanel resetPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        ResetButton resetButton = new ResetButton("Reset");
        resetButton.setName("ButtonReset");
        resetButton.setBackground(new Color(253, 211, 73));
        resetButton.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 55));
        resetButton.setBorderPainted(false);
        resetButton.addActionListener(e -> {
            for (Cell[] row : board) {
                for (Cell cell : row) {
                    cell.setEnabled(true);
                    cell.setText(" ");
                    cell.setBackground(new Color(165, 214, 125));
                }
            }
            isPlayer1Turn = true;
        });
        resetPanel.add(resetButton);

        return resetPanel;
    }

    public void disableCells() {
        for (Cell[] row : board) {
            for (Cell cell : row) {
                cell.setEnabled(false);
            }
        }
    }
}