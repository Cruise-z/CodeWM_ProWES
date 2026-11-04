#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] == player_id && board[i+1] == player_id && board[i+2] == player_id) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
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

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if all positions are filled
    for (int cell : board) {
        if (cell == 0) {
            return false; // There's an empty cell, game is not a draw yet
        }
    }
    
    // Board is full, check if there's a winner
    // If there's no winner, it's a draw
    return !check_win(board, 1) && !check_win(board, 2);
}