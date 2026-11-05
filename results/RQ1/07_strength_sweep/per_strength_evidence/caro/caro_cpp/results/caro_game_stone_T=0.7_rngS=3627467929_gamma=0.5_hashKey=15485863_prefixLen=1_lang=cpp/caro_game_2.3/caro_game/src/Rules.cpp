#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    // Initialize all board positions to false (empty)
    std::fill(board_, board_ + BOARD_SIZE, false);
}

Rules::~Rules() {
    // Destructor implementation (if needed)
}

bool Rules::check_win() {
    // Check rows
    if (check_rows()) {
        return true;
    }
    
    // Check columns
    if (check_columns()) {
        return true;
    }
    
    // Check diagonals
    if (check_diagonals()) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() {
    // Check if all positions are filled
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (!board_[i]) {
            return false; // Found an empty position
        }
    }
    return true; // All positions filled, it's a draw
}

void Rules::reset_game() {
    // Reset all board positions to false (empty)
    std::fill(board_, board_ + BOARD_SIZE, false);
}

void Rules::set_board_state(const bool board[9]) {
    // Copy the provided board state to our internal board
    std::copy(board, board + BOARD_SIZE, board_);
}

void Rules::get_board_state(bool board[9]) const {
    // Copy our internal board state to the provided board
    std::copy(board_, board_ + BOARD_SIZE, board);
}

bool Rules::check_rows() const {
    // Check each row for a win
    for (int row = 0; row < 3; ++row) {
        int startIndex = row * 3;
        if (board_[startIndex] && 
            board_[startIndex] == board_[startIndex + 1] && 
            board_[startIndex] == board_[startIndex + 2]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_columns() const {
    // Check each column for a win
    for (int col = 0; col < 3; ++col) {
        if (board_[col] && 
            board_[col] == board_[col + 3] && 
            board_[col] == board_[col + 6]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_diagonals() const {
    // Check main diagonal (top-left to bottom-right)
    if (board_[0] && 
        board_[0] == board_[4] && 
        board_[0] == board_[8]) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board_[2] && 
        board_[2] == board_[4] && 
        board_[2] == board_[6]) {
        return true;
    }
    
    return false;
}