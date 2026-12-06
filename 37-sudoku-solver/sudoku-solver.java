class Solution {

    boolean isSafe(char board[][], int r, int c, int dig)
    {
        int sr = (r/3)*3;
        int sc = (c/3) * 3;

        for(int j =0; j<9; j++)
        {
            if(board[r][j] == dig)
            {
                return false;
            }
        }

        for(int i =0; i<9; i++)
        {
            if(board[i][c] == dig)
            {
                return false;
            }
        }

        for(int i = sr; i<=sr+2; i++)
        {
            for(int j = sc; j<=sc+2; j++)
            {
                if(board[i][j] == dig)
                {
                    return false;
                }
            }
        }

        return true;
    }

    boolean help(char[][] board, int r, int c)
    {
        int nextR = r;
        int nextC = c+1;

        if(nextC == 9)
        {
            nextR = r+1;
            nextC = 0;
        }

        if(r==9)
        return true;

        if(board[r][c] != '.')
        {
            return help(board, nextR, nextC);
        }

        for(char i = '1'; i<='9'; i++)
        {
            if(isSafe(board, r, c, i))
            {
                board[r][c] = i;
                if(help(board, nextR, nextC))
                {
                    return true;
                }
                board[r][c] = '.';
            }
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        help(board, 0, 0);
    }
}