#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& board) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
        return true;
    }
    
    if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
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
    // Check if position is valid
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Check if position is already occupied
    return board[position] == 0;
}