#include "Rules.h"
#include <vector>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize an empty board state
    board_ = std::vector<char>(9, ' ');
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() {
    // No dynamic memory to clean up in this simple implementation
}

/**
 * @brief Check if the current board state results in a win
 * 
 * Evaluates the current game board to determine if there is a winner
 * based on standard Tic-Tac-Toe win conditions (three in a row).
 * 
 * @return true if there is a winning condition
 * @return false otherwise
 */
bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_[i] != ' ' && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; i++) {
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
 * @brief Check if the game has ended in a draw
 * 
 * Determines whether all positions on the board are filled
 * and no player has won, indicating a draw.
 * 
 * @return true if the game is a draw
 * @return false otherwise
 */
bool Rules::check_draw() const {
    // Check if all positions are filled
    for (char cell : board_) {
        if (cell == ' ') {
            return false;
        }
    }
    
    // If board is full and no win, it's a draw
    return !check_win();
}

/**
 * @brief Validate if a move at the specified position is legal
 * 
 * Checks if placing a mark at the given position is valid
 * according to game rules (within bounds and not occupied).
 * 
 * @param position The position (0-8) to validate
 * @return true if the position is valid for a move
 * @return false otherwise
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if position is already occupied
    return board_[position] == ' ';
}

/**
 * @brief Place a mark at the specified position
 * 
 * Updates the board with a player's mark at the given position.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param mark The mark to place ('X' or 'O')
 * @return true if the mark was successfully placed
 * @return false if the position is invalid or already occupied
 */
bool Rules::place_mark(int position, char mark) {
    if (!is_valid_move(position)) {
        return false;
    }
    
    board_[position] = mark;
    return true;
}

/**
 * @brief Get the current board state
 * 
 * Returns a copy of the current board state.
 * 
 * @return std::vector<char> The current board state
 */
std::vector<char> Rules::get_board() const {
    return board_;
}