#include "Rules.h"
#include <cstring>

bool Rules::check_win() const {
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

bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board[i] == 0) {
            return false;
        }
    }
    
    // If no winner and board is full, it's a draw
    return !check_win();
}

bool Rules::is_valid_move(int position) const {
    // Position must be within bounds (0-8)
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Position must be empty
    return board[position] == 0;
}

bool Rules::apply_move(int position, int player_id) {
    // Validate inputs
    if (position < 0 || position > 8) {
        return false;
    }
    
    if (player_id != 1 && player_id != 2) {
        return false;
    }
    
    // Check if position is valid
    if (board[position] != 0) {
        return false;
    }
    
    // Apply the move
    board[position] = player_id;
    return true;
}

void Rules::reset_game() {
    std::memset(board, 0, sizeof(board));
}