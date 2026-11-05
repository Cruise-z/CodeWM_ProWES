#include "Rules.h"
#include <algorithm>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    initialize_board();
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic allocation, so nothing to clean up
}

/**
 * @brief Initialize the board with empty spaces
 */
void Rules::initialize_board() {
    std::fill(board_, board_ + BOARD_SIZE, ' ');
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * @return true if there is a winner
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    return check_winner();
}

/**
 * @brief Check if the game is a draw
 * 
 * @return true if the game is a draw
 * @return false if the game is not a draw
 */
bool Rules::check_draw() const {
    return check_for_draw();
}

/**
 * @brief Check if a position is valid (0-8)
 * 
 * @param position The position to validate
 * @return true if the position is valid
 * @return false if the position is invalid
 */
bool Rules::is_valid_position(int position) const {
    return position >= 0 && position < BOARD_SIZE;
}

/**
 * @brief Check if a position is empty
 * 
 * @param position The position to check
 * @return true if the position is empty
 * @return false if the position is occupied
 */
bool Rules::is_position_empty(int position) const {
    if (!is_valid_position(position)) {
        return false;
    }
    return board_[position] == ' ';
}

/**
 * @brief Mark a position with a player's symbol
 * 
 * @param position The position to mark
 * @param player_symbol The symbol representing the player ('X' or 'O')
 * @return true if the position was successfully marked
 * @return false if the position was invalid or already occupied
 */
bool Rules::mark_position(int position, char player_symbol) {
    if (!is_valid_position(position)) {
        return false;
    }
    
    if (!is_position_empty(position)) {
        return false;
    }
    
    board_[position] = player_symbol;
    return true;
}

/**
 * @brief Get the current board state
 * 
 * @return A const reference to the board array
 */
const char* Rules::get_board() const {
    return board_;
}

/**
 * @brief Check for winning combinations
 * 
 * @return true if there is a winner
 * @return false otherwise
 */
bool Rules::check_winner() const {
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
 * @brief Check for a draw condition
 * 
 * @return true if the game is a draw
 * @return false otherwise
 */
bool Rules::check_for_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (board_[i] == ' ') {
            return false;
        }
    }
    
    // If no winner and board is full, it's a draw
    return !check_winner();
}