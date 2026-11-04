#include "Rules.h"
#include <vector>

// Default board state - empty board represented by -1
// 0-8 positions, -1 means empty, 0 means player1, 1 means player2
static std::vector<int> board(9, -1);

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] != -1 && board[i] == board[i+1] && board[i] == board[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[i] != -1 && board[i] == board[i+3] && board[i] == board[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] != -1 && board[0] == board[4] && board[0] == board[8]) {
        return true;
    }
    if (board[2] != -1 && board[2] == board[4] && board[2] == board[6]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() const {
    // Check if all positions are filled and no winner
    for (int i = 0; i < 9; i++) {
        if (board[i] == -1) {
            return false; // There's an empty position
        }
    }
    return !check_win(); // Draw if board is full and no winner
}

bool Rules::is_valid_move(int position) const {
    // Position must be within 0-8 range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Position must be empty
    return board[position] == -1;
}