#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<std::vector<int>>& board, int player_id) const {
    // Check rows
    for (int i = 0; i < 3; i++) {
        if (board[i][0] == player_id && board[i][1] == player_id && board[i][2] == player_id) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[0][i] == player_id && board[1][i] == player_id && board[2][i] == player_id) {
            return true;
        }
    }
    
    // Check main diagonal (top-left to bottom-right)
    if (board[0][0] == player_id && board[1][1] == player_id && board[2][2] == player_id) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board[0][2] == player_id && board[1][1] == player_id && board[2][0] == player_id) {
        return true;
    }
    
    // No win condition found
    return false;
}