import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[8][8];
        for (int i = 0; i < 8; i++) {
            board[i] = sc.next().toCharArray();
        }

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (board[r][c] == '*') {
                    if (check(board, r, c)) {
                        System.out.println((r + 1) + " " + (c + 1));
                        return;
                    }
                }
            }
        }
    }

    private static boolean check(char[][] b, int r, int c) {
        // 检查行
        for (int j = 0; j < 8; j++) if (b[r][j] != '*') return false;
        // 检查列
        for (int i = 0; i < 8; i++) if (b[i][c] != '*') return false;
        // ↘ 对角线
        for (int i = -7; i <= 7; i++) {
            int x = r + i, y = c + i;
            if (x >= 0 && x < 8 && y >= 0 && y < 8 && b[x][y] != '*') return false;
        }
        // ↙ 对角线
        for (int i = -7; i <= 7; i++) {
            int x = r + i, y = c - i;
            if (x >= 0 && x < 8 && y >= 0 && y < 8 && b[x][y] != '*') return false;
        }
        return true;
    }
}
