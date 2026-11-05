#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() : current_player_(1) {
    // Initialize the board with zeros (empty positions)
    for (int i = 0; i < 9; ++i) {
        board_[i] = 0;
    }
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory allocation in this implementation,
    // so nothing to clean up
}

/**
 * @brief Check if the current board state results in a win
 * 
 * Evaluates the current game board to determine if there is a winning
 * combination of marks (three in a row, column, or diagonal).
 * 
 * @return true if there is a winner, false otherwise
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
 * @brief Check if the game has ended in a draw
 * 
 * Determines whether all positions on the board are filled
 * and no player has won, indicating a draw.
 * 
 * @return true if the game is a draw, false otherwise
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; ++i) {
        if (board_[i] == 0) {
            return false;
        }
    }
    
    // If we get here, all positions are filled
    // Check if there's a winner
    return !check_win();
}

/**
 * @brief Get the current player's turn
 * 
 * Returns which player's turn it currently is (typically 1 or 2).
 * 
 * @return int representing the current player number (1 or 2)
 */
int Rules::get_current_player() const {
    return current_player_;
}

/**
 * @brief Set the current player's turn
 * 
 * Updates which player's turn it currently is.
 * 
 * @param player_number The player number (1 or 2) whose turn it now is
 */
void Rules::set_current_player(int player_number) {
    if (player_number == 1 || player_number == 2) {
        current_player_ = player_number;
    }
}

/**
 * @brief Mark a position on the board with a player's mark
 * 
 * Places a mark (typically X or O) at the specified position on the board.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player_number The player number (1 or 2) placing the mark
 */
void Rules::place_mark(int position, int player_number) {
    if (is_valid_position(position) && (player_number == 1 || player_number == 2)) {
        board_[position] = player_number;
    }
}

/**
 * @brief Check if a position is valid (empty and within bounds)
 * 
 * Validates whether a given position is available for marking.
 * 
 * @param position The position (0-8) to validate
 * @return true if the position is valid, false otherwise
 */
bool Rules::is_valid_position(int position) const {
    return (position >= 0 && position < 9 && board_[position] == 0);
}