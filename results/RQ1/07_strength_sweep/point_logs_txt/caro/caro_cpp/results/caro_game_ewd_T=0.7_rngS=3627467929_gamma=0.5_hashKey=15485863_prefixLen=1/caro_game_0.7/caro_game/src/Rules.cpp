#include "Rules.h"
#include <vector>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize an empty board state
    board_state_.resize(9, 0); // 0 represents empty, 1 represents player1, 2 represents player2
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // Destructor implementation
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * @return true if there is a winning condition
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_state_[i] != 0 && 
            board_state_[i] == board_state_[i+1] && 
            board_state_[i] == board_state_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_state_[i] != 0 && 
            board_state_[i] == board_state_[i+3] && 
            board_state_[i] == board_state_[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_state_[0] != 0 && 
        board_state_[0] == board_state_[4] && 
        board_state_[0] == board_state_[8]) {
        return true;
    }

    if (board_state_[2] != 0 && 
        board_state_[2] == board_state_[4] && 
        board_state_[2] == board_state_[6]) {
        return true;
    }

    return false;
}

/**
 * @brief Check if the game ended in a draw
 * 
 * @return true if the game is a draw
 * @return false if the game is not yet over
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board_state_[i] == 0) {
            return false;
        }
    }
    return true;
}

/**
 * @brief Validate if a move is allowed at the specified position
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid
 * @return false if the move is invalid
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position > 8) {
        return false;
    }

    // Check if position is already occupied
    return board_state_[position] == 0;
}

/**
 * @brief Get the current game state
 * 
 * @return true if the game is still ongoing
 * @return false if the game has ended (win or draw)
 */
bool Rules::is_game_over() const {
    return check_win() || check_draw();
}