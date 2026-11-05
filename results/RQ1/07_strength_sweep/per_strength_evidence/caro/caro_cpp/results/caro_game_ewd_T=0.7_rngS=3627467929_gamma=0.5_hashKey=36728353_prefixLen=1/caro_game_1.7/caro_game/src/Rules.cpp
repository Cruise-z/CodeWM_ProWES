#include "Rules.h"
#include <cstring>

/**
 * @brief Construct a new Rules object
 * 
 * Initializes the rules engine with an empty game board
 */
Rules::Rules() {
    // Initialize the board with zeros (empty positions)
    std::memset(board_, 0, sizeof(board_));
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory allocation in this class, so nothing to clean up
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if any player has won
 * 
 * @return true if there is a winner
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < BOARD_SIZE; i += 3) {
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
 * Determines if all positions are filled and no player has won
 * 
 * @return true if the game is a draw
 * @return false if the game is not a draw
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (board_[i] == 0) {
            return false;
        }
    }

    // If no winner and board is full, it's a draw
    return !check_win();
}

/**
 * @brief Validate if a move is legal
 * 
 * Checks if placing a mark at the specified position is valid
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid
 * @return false if the move is invalid
 */
bool Rules::is_valid_move(int position) const {
    // Position must be within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }

    // Position must be empty
    return board_[position] == 0;
}

/**
 * @brief Get the current board state
 * 
 * Returns the internal representation of the board
 * 
 * @return A constant reference to the board state
 */
const int* Rules::get_board() const {
    return board_;
}

/**
 * @brief Place a mark on the board
 * 
 * Updates the board with a player's mark at the specified position
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player The player identifier (1 or 2)
 * @return true if the mark was successfully placed
 * @return false if the position is invalid or already occupied
 */
bool Rules::place_mark(int position, int player) {
    // Validate player
    if (player != 1 && player != 2) {
        return false;
    }

    // Validate move
    if (!is_valid_move(position)) {
        return false;
    }

    // Place the mark
    board_[position] = player;
    return true;
}