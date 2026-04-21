public class UC1 {
    public static void main(String[] args) {
        char[][] board = createEmptyBoard(3, 3);
        printBoard(board);
    }

    private static char[][] createEmptyBoard(int rows, int cols) {
        char[][] board = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] = '-';
            }
        }
        return board;
    }

    private static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (int c = 0; c < row.length; c++) {
                System.out.print(row[c]);
                if (c < row.length - 1) {
                    System.out.print(' ');
                }
            }
            System.out.println();
        }
    }
}
