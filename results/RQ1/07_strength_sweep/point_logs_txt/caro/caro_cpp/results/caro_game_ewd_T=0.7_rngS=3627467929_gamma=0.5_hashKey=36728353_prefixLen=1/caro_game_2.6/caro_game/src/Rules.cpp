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
    for (int i = 0; i < BOARD_SIZE; i += 3) {
        if (board_[i] != 0 && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; i++) {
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
 * Determines if the game has ended in a draw (board full with no winner).
 * 
 * @return true if the game is a draw
 * @return false if the game is not a draw
 */
bool Rules::is_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < BOARD_SIZE; i++) {
        if (board_[i] == 0) {
            return false;
        }
    }
    
    // If board is full and no winner, it's a draw
    return !check_win();
}

/**
 * @brief Validate if a move at the specified position is legal
 * 
 * Checks if placing a mark at the given position is valid according to game rules.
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
 * Returns the current state of the game board represented as an array.
 * Each element represents a position on the board (0-8), with values:
 * - 0: empty position
 * - 1: player 1's mark ('X')
 * - 2: player 2's mark ('O')
 * 
 * @return const int* pointer to the board state array
 */
const int* Rules::get_board_state() const {
    return board_;
}

/**
 * @brief Place a mark at the specified position
 * 
 * Updates the board state by placing a mark at the given position.
 * Assumes the move is valid (checked via is_valid_move).
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player_id The ID of the player (1 or 2) placing the mark
 */
void Rules::place_mark(int position, int player_id) {
    // Valid player IDs are 1 and 2
    if (player_id != 1 && player_id != 2) {
        return; // Invalid player ID
    }
    
    // Valid position range
    if (position < 0 || position >= BOARD_SIZE) {
        return; // Invalid position
    }
    
    // Only place mark if position is empty
    if (board_[position] == 0) {
        board_[position] = player_id;
    }
}