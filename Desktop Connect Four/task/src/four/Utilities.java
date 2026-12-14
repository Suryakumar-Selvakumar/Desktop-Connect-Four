package four;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Utilities {
    public static String PLAYER1MARKER = "X";
    public static String PLAYER2MARKER = "O";

    public static int getFreeCellInColumn(int boardCol, Cell[][] board) {
        for (int i = 0; i < 6; i++) {
            Cell cell = board[i][boardCol];
            if (cell.getText().equals(" ")) {
                return i;
            }
        }

        return -1;
    }

    public static int[] getBoardCoords(int row, int col) {
        int boardRow = row - 1;
        int boardCol = switch (col) {
            case 65 -> 0;
            case 66 -> 1;
            case 67 -> 2;
            case 68 -> 3;
            case 69 -> 4;
            case 70 -> 5;
            case 71 -> 6;
            default -> throw new IllegalStateException("Unexpected value: " + col);
        };

        return new int[]{boardRow, boardCol};
    }

    public static void colorWinPattern(int[][] pattern, Cell[][] board) {
        for (int[] coord : pattern) board[coord[0]][coord[1]].setBackground(new Color(0, 217, 102));
    }

    public static boolean isGameOver(int row, int col, Cell[][] board, String marker) {
        int[][] horizontalWin = isHorizontalWin(row, col, board, marker);
        if (null != horizontalWin) {
            colorWinPattern(horizontalWin, board);
            return true;
        }

        int[][] verticalWin = isVerticalWin(row, col, board, marker);
        if (null != verticalWin) {
            colorWinPattern(verticalWin, board);
            return true;
        }

        int[][] diagonalWin = isDiagonalWin(row, col, board, marker);
        if (null != diagonalWin) {
            colorWinPattern(diagonalWin, board);
            return true;
        }

        return false;
    }

    public static int[][] getPattern(List<Integer> coords) {
        int[][] pattern = new int[4][2];

        int x = 0;
        for (int i = 0; i < coords.size(); i += 2) {
            pattern[x] = new int[]{coords.get(i), coords.get(i + 1)};
            x++;
        }

        return pattern;
    }

    public static int[][] isHorizontalWin(int row, int col, Cell[][] board, String marker) {
        int[][] winPattern1 = getPattern(List.of(row, col - 3, row, col - 2, row, col - 1, row, col));
        int[][] winPattern2 = getPattern(List.of(row, col - 2, row, col - 1, row, col, row, col + 1));
        int[][] winPattern3 = getPattern(List.of(row, col - 1, row, col, row, col + 1, row, col + 2));
        int[][] winPattern4 = getPattern(List.of(row, col, row, col + 1, row, col + 2, row, col + 3));

        ArrayList<int[][]> winPatterns = new ArrayList<>(List.of(winPattern1, winPattern2, winPattern3, winPattern4));

        return getWinningPattern(board, marker, winPatterns);
    }

    private static int[][] getWinningPattern(Cell[][] board, String marker, ArrayList<int[][]> winPatterns) {
        for (int[][] winPattern : winPatterns) {
            if (Arrays.stream(winPattern).allMatch(cell -> isEqual(cell[0], cell[1], board, marker)))
                return winPattern;
        }

        return null;
    }

    public static int[][] isVerticalWin(int row, int col, Cell[][] board, String marker) {
        int[][] winPattern1 = getPattern(List.of(row - 3, col, row - 2, col, row - 1, col, row, col));
        int[][] winPattern2 = getPattern(List.of(row - 2, col, row - 1, col, row, col, row + 1, col));
        int[][] winPattern3 = getPattern(List.of(row - 1, col, row, col, row + 1, col, row + 2, col));
        int[][] winPattern4 = getPattern(List.of(row, col, row + 1, col, row + 2, col, row + 3, col));

        ArrayList<int[][]> winPatterns = new ArrayList<>(List.of(winPattern1, winPattern2, winPattern3, winPattern4));

        return getWinningPattern(board, marker, winPatterns);
    }

    public static int[][] isDiagonalWin(int row, int col, Cell[][] board, String marker) {
        int[][] winPattern1 = getPattern(List.of(row, col, row - 1, col + 1, row - 2, col + 2, row - 3, col + 3));
        int[][] winPattern2 = getPattern(List.of(row + 1, col - 1, row, col, row - 1, col + 1, row - 2, col + 2));
        int[][] winPattern3 = getPattern(List.of(row + 2, col - 2, row + 1, col - 1, row, col, row - 1, col + 1));
        int[][] winPattern4 = getPattern(List.of(row + 3, col - 3, row + 2, col - 2, row + 1, col - 1, row, col));
        int[][] winPattern5 = getPattern(List.of(row - 3, col - 3, row - 2, col - 2, row - 1, col - 1, row, col));
        int[][] winPattern6 = getPattern(List.of(row - 2, col - 2, row - 1, col - 1, row, col, row + 1, col + 1));
        int[][] winPattern7 = getPattern(List.of(row - 1, col - 1, row, col, row + 1, col + 1, row + 2, col + 2));
        int[][] winPattern8 = getPattern(List.of(row, col, row + 1, col + 1, row + 2, col + 2, row + 3, col + 3));

        ArrayList<int[][]> winPatterns = new ArrayList<>(List.of(winPattern1, winPattern2, winPattern3, winPattern4,
                winPattern5, winPattern6, winPattern7, winPattern8));

        return getWinningPattern(board, marker, winPatterns);
    }

    public static boolean isEqual(int row, int col, Cell[][] board, String marker) {
        if (row < 0 || row > 5 || col < 0 || col > 6)
            return false;

        return board[row][col].getText().equals(marker);
    }
}
