#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<std::vector<int>>& board) const {
    // Check rows
    for (int i = 0; i < 3; i++) {
        if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns
    for (int j = 0; j < 3; j++) {
        if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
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
    // Check if the board is full (no zeros left)
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == 0) {
                return false;
            }
        }
    }
    
    // Board is full, check if there's a winner (should not be the case if draw)
    return !check_win(board);
}

bool Rules::is_valid_position(int row, int col, const std::vector<std::vector<int>>& board) const {
    // Check if row and column are within bounds
    if (row < 0 || row >= 3 || col < 0 || col >= 3) {
        return false;
    }
    
    // Check if the position is empty
    return board[row][col] == 0;
}