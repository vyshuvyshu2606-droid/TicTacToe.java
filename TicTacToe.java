import java.util.Scanner;

public class TicTacToe {
    static char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};

    public static void printBoard() {
        System.out.println();
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    public static boolean checkWinner(char player) {
        return (board[0] == player && board[1] == player && board[2] == player) ||
               (board[3] == player && board[4] == player && board[5] == player) ||
               (board[6] == player && board[7] == player && board[8] == player) ||
               (board[0] == player && board[3] == player && board[6] == player) ||
               (board[1] == player && board[4] == player && board[7] == player) ||
               (board[2] == player && board[5] == player && board[8] == player) ||
               (board[0] == player && board[4] == player && board[8] == player) ||
               (board[2] == player && board[4] == player && board[6] == player);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char player = 'X';
        int moves = 0;

        System.out.println("----- TIC TAC TOE -----");

        while (moves < 9) {
            printBoard();

            System.out.print("Player " + player + ", choose a position (1-9): ");
            int position = sc.nextInt();

            if (position < 1 || position > 9 ||
                board[position - 1] == 'X' || board[position - 1] == 'O') {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            board[position - 1] = player;
            moves++;

            if (checkWinner(player)) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        if (moves == 9 && !checkWinner('X') && !checkWinner('O')) {
            printBoard();
            System.out.println("It's a Draw!");
        }

        sc.close();
    }
}