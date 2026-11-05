#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& board) const {
    return check_winner(board, 1) || check_winner(board, 2);
}

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if board is full (no empty spaces)
    for (int cell : board) {
        if (cell == 0) {
            return false; // Found an empty cell, game not over
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win(board);
}

bool Rules::check_winner(const std::vector<int>& board, int player) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] == player && board[i+1] == player && board[i+2] == player) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[i] == player && board[i+3] == player && board[i+6] == player) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] == player && board[4] == player && board[8] == player) {
        return true;
    }
    
    if (board[2] == player && board[4] == player && board[6] == player) {
        return true;
    }
    
    return false;
}