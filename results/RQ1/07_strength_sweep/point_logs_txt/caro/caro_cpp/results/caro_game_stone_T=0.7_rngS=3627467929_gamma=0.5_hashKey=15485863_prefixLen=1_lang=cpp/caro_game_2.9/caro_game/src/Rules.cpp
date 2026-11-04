#include "Rules.h"
#include "Player.h"

Rules::Rules() {
    // Initialize all board positions to false (empty)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_[i] = false;
    }
}

Rules::~Rules() {
    // Destructor implementation (empty in this case)
}

bool Rules::check_win() const {
    // Check rows
    for (int row = 0; row < 3; ++row) {
        if (board_[row * 3] && 
            board_[row * 3 + 1] && 
            board_[row * 3 + 2]) {
            return true;
        }
    }

    // Check columns
    for (int col = 0; col < 3; ++col) {
        if (board_[col] && 
            board_[col + 3] && 
            board_[col + 6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] && board_[4] && board_[8]) {
        return true;
    }
    
    if (board_[2] && board_[4] && board_[6]) {
        return true;
    }

    // No winning condition found
    return false;
}