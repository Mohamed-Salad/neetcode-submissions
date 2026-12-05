class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> []rows = new HashSet[9];
        Set<Character>[]  cols = new HashSet[9];
        Set<Character> [] tables = new HashSet[9];
        for(int i =0;i<9;i++){
            rows[i] = new HashSet<>();
            cols[i] = new HashSet <>();
            tables[i] = new HashSet<>();
        }
        for(int r = 0;r<9;r++){
            for(int c = 0; c<9;c++){
                char d = board[r][c];

     if (d == '.') continue;            // empty cell: skip
            int b = (r / 3) * 3 + (c / 3);     // b = which box this cell is in

            if (rows[r].contains(d) || cols[c].contains(d) || tables[b].contains(d)) {
                return false;                  // d already seen in its row, column or box
            }
            rows[r].add(d);
            cols[c].add(d);
            tables[b].add(d);
        }
    }
    return true;  
}
}
