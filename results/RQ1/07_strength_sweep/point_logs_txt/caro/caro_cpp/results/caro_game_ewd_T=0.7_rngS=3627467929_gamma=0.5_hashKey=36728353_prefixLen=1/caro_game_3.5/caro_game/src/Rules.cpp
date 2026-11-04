#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board with empty spaces
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_[i] = ' ';
    }
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory allocation, so nothing to clean up
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if a player has won.
 * 
 * @return true if there is a winner, false otherwise
 */
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < BOARD_SIZE; i += 3) {
        if (board_[i] != ' ' && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_[i] != ' ' && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] != ' ' && board_[0] == board_[4] && board_[0] == board_[8]) {
        return true;
    }
    if (board_[2] != ' ' && board_[2] == board_[4] && board_[2] == board_[6]) {
        return true;
    }

    return false;
}

/**
 * @brief Validate if a move is legal
 * 
 * Checks whether placing a mark at the specified position is valid.
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid, false otherwise
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if position is already occupied
    return board_[position] == ' ';
}

/**
 * @brief Get the current board state
 * 
 * Returns the current state of the game board represented as an array.
 * 
 * @return An array representing the board state
 */
const char* Rules::get_board_state() const {
    return board_;
}

/**
 * @brief Place a mark on the board
 * 
 * Places the specified player's mark at the given position.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param mark The mark ('X' or 'O') to place
 */
void Rules::place_mark(int position, char mark) {
    if (position >= 0 && position < BOARD_SIZE) {
        board_[position] = mark;
    }
}