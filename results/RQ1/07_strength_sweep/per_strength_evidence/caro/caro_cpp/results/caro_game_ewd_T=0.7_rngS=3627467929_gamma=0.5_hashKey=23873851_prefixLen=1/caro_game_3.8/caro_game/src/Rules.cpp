#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& board) const {
    // Check all winning combinations
    // Rows
    if (board[0] != 0 && board[0] == board[1] && board[1] == board[2]) {
        return true;
    }
    if (board[3] != 0 && board[3] == board[4] && board[4] == board[5]) {
        return true;
    }
    if (board[6] != 0 && board[6] == board[7] && board[7] == board[8]) {
        return true;
    }
    
    // Columns
    if (board[0] != 0 && board[0] == board[3] && board[3] == board[6]) {
        return true;
    }
    if (board[1] != 0 && board[1] == board[4] && board[4] == board[7]) {
        return true;
    }
    if (board[2] != 0 && board[2] == board[5] && board[5] == board[8]) {
        return true;
    }
    
    // Diagonals
    if (board[0] != 0 && board[0] == board[4] && board[4] == board[8]) {
        return true;
    }
    if (board[2] != 0 && board[2] == board[4] && board[4] == board[6]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if the board is full (no empty cells)
    for (int cell : board) {
        if (cell == 0) {
            return false; // Found an empty cell
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win(board);
}