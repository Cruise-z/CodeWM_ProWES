#include "Rules.h"
#include "Player.h"

// Constructor implementation
Rules::Rules() {
    // Initialize all board positions to false (empty)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_[i] = false;
    }
}

// Destructor implementation
Rules::~Rules() {
    // No dynamic memory to clean up, but kept for consistency
}

// Check if there is a winner
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < BOARD_SIZE; i += 3) {
        if (board_[i] && board_[i+1] && board_[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_[i] && board_[i+3] && board_[i+6]) {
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