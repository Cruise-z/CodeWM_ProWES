#include "Rules.h"
#include <cstring>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board with zeros (empty positions)
    std::memset(board_, 0, sizeof(board_));
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory to clean up, but kept for consistency
}

/**
 * @brief Check if the current board state results in a win
 * 
 * Evaluates the current game board to determine if there is a winner
 * based on standard Tic-Tac-Toe winning conditions (three in a row).
 * 
 * @return true if there is a winning condition
 * @return false otherwise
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
 * @brief Check if the game has ended in a draw
 * 
 * Determines whether all positions on the board are filled
 * and no player has won, indicating a draw.
 * 
 * @return true if the game is a draw
 * @return false otherwise
 */
bool Rules::check_draw() const {
    // Check if all positions are filled (no zeros left)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (board_[i] == 0) {
            return false;
        }
    }
    
    // If we get here, all positions are filled but no one has won
    return true;
}

/**
 * @brief Validate if a move at the specified position is allowed
 * 
 * Checks whether placing a mark at the given position is valid
 * according to game rules (within bounds and not occupied).
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid
 * @return false otherwise
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if position is already occupied
    return board_[position] == 0;
}

/**
 * @brief Get the current board state
 * 
 * Returns the internal representation of the board state.
 * 
 * @return A constant reference to the board state
 */
const int* Rules::get_board_state() const {
    return board_;
}

/**
 * @brief Update the board with a player's move
 * 
 * Places a player's mark (1 for player1, -1 for player2) at the specified position.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player_id The ID of the player making the move (1 or -1)
 * @return true if the move was successfully placed
 * @return false if the position is invalid or already occupied
 */
bool Rules::make_move(int position, int player_id) {
    // Validate player ID
    if (player_id != 1 && player_id != -1) {
        return false;
    }
    
    // Validate position and check if move is valid
    if (!is_valid_move(position)) {
        return false;
    }
    
    // Make the move
    board_[position] = player_id;
    return true;
}