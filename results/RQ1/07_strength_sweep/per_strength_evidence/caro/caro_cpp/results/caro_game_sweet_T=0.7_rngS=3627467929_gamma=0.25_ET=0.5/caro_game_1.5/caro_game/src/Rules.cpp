#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] == player_id && board[i+1] == player_id && board[i+2] == player_id) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board[i] == player_id && board[i+3] == player_id && board[i+6] == player_id) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] == player_id && board[4] == player_id && board[8] == player_id) {
        return true;
    }
    
    if (board[2] == player_id && board[4] == player_id && board[6] == player_id) {
        return true;
    }
    
    return false;
}

bool Rules::is_board_full(const std::vector<int>& board) const {
    for (int cell : board) {
        if (cell == 0) {
            return false;
        }
    }
    return true;
}

bool Rules::is_valid_move(const std::vector<int>& board, int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    return true;
}