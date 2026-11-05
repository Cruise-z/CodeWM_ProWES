#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& board) {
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

bool Rules::is_board_full(const std::vector<int>& board) {
    for (int cell : board) {
        if (cell == 0) {
            return false;
        }
    }
    return true;
}

int Rules::get_winner(const std::vector<int>& board) {
    // Check rows for winner
    for (int i = 0; i < 9; i += 3) {
        if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
            return board[i];
        }
    }
    
    // Check columns for winner
    for (int i = 0; i < 3; ++i) {
        if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
            return board[i];
        }
    }
    
    // Check diagonals for winner
    if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
        return board[0];
    }
    
    if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
        return board[2];
    }
    
    // No winner found
    return 0;
}