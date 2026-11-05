#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<std::vector<int>>& board) const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<std::vector<int>>& board) const {
    // Check if all cells are filled
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board[i][j] == 0) {
                return false;
            }
        }
    }
    
    // If no empty cells and no winner, it's a draw
    return !check_win(board);
}

bool Rules::is_valid_move(const std::vector<std::vector<int>>& board, int position) const {
    // Position must be between 0 and 8
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Calculate row and column
    int row = position / 3;
    int col = position % 3;
    
    // Cell must be empty
    return board[row][col] == 0;
}