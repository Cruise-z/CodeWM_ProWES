#include "Rules.h"
#include <stdexcept>

// Constructor implementation
Rules::Rules() {
    // Initialize all board positions to false (no marks placed)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_state[i] = false;
    }
}

// Destructor implementation
Rules::~Rules() {
    // No dynamic memory to clean up, but included for completeness
}

// Check if there is a winner
bool Rules::check_win() const {
    // Check rows, columns, and diagonals for a win
    return check_rows() || check_columns() || check_diagonals();
}

// Helper method to check rows
bool Rules::check_rows() const {
    // Check each row for three consecutive marks
    for (int row = 0; row < 3; ++row) {
        int start_index = row * 3;
        if (board_state[start_index] && 
            board_state[start_index + 1] && 
            board_state[start_index + 2]) {
            return true;
        }
    }
    return false;
}

// Helper method to check columns
bool Rules::check_columns() const {
    // Check each column for three consecutive marks
    for (int col = 0; col < 3; ++col) {
        if (board_state[col] && 
            board_state[col + 3] && 
            board_state[col + 6]) {
            return true;
        }
    }
    return false;
}

// Helper method to check diagonals
bool Rules::check_diagonals() const {
    // Check main diagonal (top-left to bottom-right)
    if (board_state[0] && board_state[4] && board_state[8]) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board_state[2] && board_state[4] && board_state[6]) {
        return true;
    }
    
    return false;
}