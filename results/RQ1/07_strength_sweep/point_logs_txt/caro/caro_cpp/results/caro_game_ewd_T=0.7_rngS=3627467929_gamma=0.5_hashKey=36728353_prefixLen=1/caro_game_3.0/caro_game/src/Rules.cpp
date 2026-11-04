#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize board to empty state (0 represents empty position)
    for (int i = 0; i < 9; ++i) {
        board_[i] = 0;
    }
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if a player has won.
 * 
 * @return true if there is a winning condition, false otherwise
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
 * Evaluates the current board state to determine if the game has ended in a draw.
 * 
 * @return true if the game is a draw, false otherwise
 */
bool Rules::is_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board_[i] == 0) {
            return false;
        }
    }
    
    // If no wins and board is full, it's a draw
    return !check_win();
}

/**
 * @brief Set the board state for rule evaluation
 * 
 * Allows the game to update the internal board representation for rule checking.
 * 
 * @param board_state An array representing the current board state (0-8)
 */
void Rules::set_board_state(const int board_state[9]) {
    for (int i = 0; i < 9; ++i) {
        board_[i] = board_state[i];
    }
}