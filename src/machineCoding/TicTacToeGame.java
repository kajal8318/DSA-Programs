package machineCoding;

import java.util.*;

class TicTacToe {
    private char[][] board;
    private int size;

    public TicTacToe(int size) {
        this.size = size;
        board = new char[size][size];
        for (char[] row : board) Arrays.fill(row, '-');
    }

    public boolean makeMove(int row, int col, char player) {
        if (board[row][col] != '-') return false;
        board[row][col] = player;
        return checkWinner(row, col, player);
    }

    private boolean checkWinner(int row, int col, char player) {
        boolean winRow = true, winCol = true, winDiag = true, winAntiDiag = true;

        for (int i = 0; i < size; i++) {
            if (board[row][i] != player) winRow = false;
            if (board[i][col] != player) winCol = false;
            if (board[i][i] != player) winDiag = false;
            if (board[i][size - i - 1] != player) winAntiDiag = false;
        }
        return winRow || winCol || winDiag || winAntiDiag;
    }

    public void printBoard() {
        for (char[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }
}

public class TicTacToeGame {
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe(3);
        Scanner sc = new Scanner(System.in);
        char player = 'X';
        int moves = 0;

        while (moves < 9) {
            game.printBoard();
            System.out.println("Enter row and col for player " + player + ":");
            int row = sc.nextInt(), col = sc.nextInt();
            if (game.makeMove(row, col, player)) {
                game.printBoard();
                System.out.println("Player " + player + " wins!");
                return;
            }
            player = (player == 'X') ? 'O' : 'X';
            moves++;
        }
        game.printBoard();
        System.out.println("It's a draw!");
    }
}
