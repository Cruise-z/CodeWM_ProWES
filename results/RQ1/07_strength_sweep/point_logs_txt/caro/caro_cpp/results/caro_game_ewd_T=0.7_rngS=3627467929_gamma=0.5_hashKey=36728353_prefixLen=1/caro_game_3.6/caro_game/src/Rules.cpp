#include "Rules.h"
#include <cstring>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board to all empty positions (0)
    std::memset(board_, 0, sizeof(board_));
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory to clean up, but keeping destructor for consistency
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if any player has won.
 * 
 * @return true if there is a winning condition
 * @return false if no player has won yet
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
 * @brief Check if the game ended in a draw
 * 
 * Evaluates if all positions on the board are filled with no winner.
 * 
 * @return true if the game is a draw
 * @return false if the game is not over yet
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board_[i] == 0) {
            return false; // There's an empty position, game is not over
        }
    }
    
    // All positions filled but no winner means a draw
    return !check_win();
}

/**
 * @brief Validate if a move at the specified position is legal
 * 
 * Checks if a given position is valid (within bounds and unoccupied).
 * 
 * @param position The position (0-8) to validate
 * @return true if the position is valid for a move
 * @return false if the position is invalid or already occupied
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if position is already occupied
    return board_[position] == 0;
}

/**
 * @brief Get the current state of a specific position
 * 
 * Returns the player identifier (1 or 2) for a given position, or 0 if empty.
 * 
 * @param position The position (0-8) to query
 * @return int The player identifier (1, 2) or 0 if empty
 */
int Rules::get_position_state(int position) const {
    if (position < 0 || position > 8) {
        return 0; // Invalid position returns empty state
    }
    return board_[position];
}

/**
 * @brief Set the state of a specific position
 * 
 * Updates the board state at the specified position with the given player ID.
 * 
 * @param position The position (0-8) to update
 * @param player_id The player identifier (1 or 2) to set at the position
 */
void Rules::set_position_state(int position, int player_id) {
    if (position >= 0 && position < 9 && (player_id == 0 || player_id == 1 || player_id == 2)) {
        board_[position] = player_id;
    }
}