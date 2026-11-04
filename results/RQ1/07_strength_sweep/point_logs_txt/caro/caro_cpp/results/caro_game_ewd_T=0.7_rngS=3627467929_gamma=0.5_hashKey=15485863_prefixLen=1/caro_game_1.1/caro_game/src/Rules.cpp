#include "Rules.h"
#include <stdexcept>

Rules::Rules() : board(9, 0) {}  // Initialize 3x3 board with all positions empty (0)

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

bool Rules::is_board_full() const {
    for (int i = 0; i < 9; ++i) {
        if (board[i] == 0) {
            return false;
        }
    }
    return true;
}

int Rules::get_position_state(int position) const {
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    return board[position];
}

bool Rules::place_mark(int position, int player_id) {
    if (position < 0 || position > 8) {
        return false;
    }
    
    if (player_id != 1 && player_id != 2) {
        return false;
    }
    
    if (board[position] != 0) {
        return false;  // Position already occupied
    }
    
    board[position] = player_id;
    return true;
}