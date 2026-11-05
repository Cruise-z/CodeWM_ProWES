#include "Rules.h"
#include <algorithm>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board with empty cells
    std::fill(board_, board_ + BOARD_SIZE, EMPTY);
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

/**
 * @brief Check if there is a winner in the current game state
 * 
 * @return true if there is a winning condition
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    // Check for wins by either player
    return check_horizontal_win(PLAYER_X) || 
           check_vertical_win(PLAYER_X) || 
           check_diagonal_win(PLAYER_X) ||
           check_horizontal_win(PLAYER_O) || 
           check_vertical_win(PLAYER_O) || 
           check_diagonal_win(PLAYER_O);
}

/**
 * @brief Check if the game is a draw (no more valid moves)
 * 
 * @return true if the game is a draw
 * @return false if there are still valid moves available
 */
bool Rules::check_draw() const {
    // Check if there are any empty cells left
    return std::find(board_, board_ + BOARD_SIZE, EMPTY) == board_ + BOARD_SIZE;
}

/**
 * @brief Check if a move at the given position is valid
 * 
 * @param position The position (0-8) to check
 * @return true if the position is valid and unoccupied
 * @return false if the position is invalid or already occupied
 */
bool Rules::is_valid_move(int position) const {
    // Validate position range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    return board_[position] == EMPTY;
}

/**
 * @brief Get the current state of the board
 * 
 * @return const int* Pointer to the board array (size 9)
 */
const int* Rules::get_board_state() const {
    return board_;
}

/**
 * @brief Set the board state for testing purposes
 * 
 * @param board Array of 9 integers representing the board state
 */
void Rules::set_board_state(const int board[9]) {
    std::copy(board, board + BOARD_SIZE, board_);
}

/**
 * @brief Check if a player has won horizontally
 * 
 * @param player The player to check (PLAYER_X or PLAYER_O)
 * @return true if the player has won horizontally
 * @return false otherwise
 */
bool Rules::check_horizontal_win(int player) const {
    // Check rows
    for (int row = 0; row < 3; ++row) {
        if (board_[row * 3] == player && 
            board_[row * 3 + 1] == player && 
            board_[row * 3 + 2] == player) {
            return true;
        }
    }
    return false;
}

/**
 * @brief Check if a player has won vertically
 * 
 * @param player The player to check (PLAYER_X or PLAYER_O)
 * @return true if the player has won vertically
 * @return false otherwise
 */
bool Rules::check_vertical_win(int player) const {
    // Check columns
    for (int col = 0; col < 3; ++col) {
        if (board_[col] == player && 
            board_[col + 3] == player && 
            board_[col + 6] == player) {
            return true;
        }
    }
    return false;
}

/**
 * @brief Check if a player has won diagonally
 * 
 * @param player The player to check (PLAYER_X or PLAYER_O)
 * @return true if the player has won diagonally
 * @return false otherwise
 */
bool Rules::check_diagonal_win(int player) const {
    // Check main diagonal (top-left to bottom-right)
    if (board_[0] == player && board_[4] == player && board_[8] == player) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board_[2] == player && board_[4] == player && board_[6] == player) {
        return true;
    }
    
    return false;
}