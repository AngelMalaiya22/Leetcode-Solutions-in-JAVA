class Solution {
    public boolean canAliceWin(int n) {
        int stonesToRemove = 10;
        boolean isAliceTurn = true;
        
        while (n >= stonesToRemove) {
            n -= stonesToRemove;
            stonesToRemove--;
            isAliceTurn = !isAliceTurn;
        }
        
        // If the loop breaks on Bob's turn, Bob couldn't move, so Alice wins.
        // If it breaks on Alice's turn, Alice couldn't move, so she loses.
        return !isAliceTurn;
    }
}