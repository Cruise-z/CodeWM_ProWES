#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board to all empty positions (0)
    for (int i = 0; i < 9; ++i) {
        board_[i] = 0;
    }
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory allocation, so nothing to clean up
}

/**
 * @brief Check if there is a winning condition on the board
 * 
 * @return true if there is a winner
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_[i] != 0 && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_[i] != 0 && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] != 0 && board_[0] == board_[4] && board_[0] == board_[8]) {
        return true;
    }
    if (board_[2] != 0 && board_[2] == board_[4] && board_[2] == board_[6]) {
        return true;
    }

    return false;
}

/**
 * @brief Check if the game is a draw
 * 
 * @return true if the game is a draw
 * @return false if the game is not a draw
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board_[i] == 0) {
            return false;  // Found an empty position
        }
    }
    // All positions filled, but no winner means it's a draw
    return !check_win();
}

/**
 * @brief Validate if a move at the given position is legal
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid
 * @return false if the move is invalid
 */
bool Rules::is_valid_move(int position) const {
    // Position must be within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Position must be empty
    return board_[position] == 0;
}