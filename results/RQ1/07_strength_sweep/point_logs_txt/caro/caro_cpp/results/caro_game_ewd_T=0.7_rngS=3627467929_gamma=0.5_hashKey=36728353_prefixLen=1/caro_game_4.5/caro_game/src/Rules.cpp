#include "Rules.h"
#include <cstring>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board with zeros (empty cells)
    std::memset(board_, 0, sizeof(board_));
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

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
 * @brief Validate if a move at the specified position is legal
 * 
 * Checks whether placing a mark at the given position is valid
 * according to the game rules.
 * 
 * @param position The position (0-8) to validate
 * @return true if the move is valid, false otherwise
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if the position is already occupied
    return board_[position] == 0;
}

/**
 * @brief Get the current board state
 * 
 * Returns the current state of the game board, represented as an array
 * where each element corresponds to a position on the board.
 * 
 * @return A constant reference to the board state array
 */
const int* Rules::get_board_state() const {
    return board_;
}

/**
 * @brief Place a mark on the board at the specified position
 * 
 * Updates the board state by placing a mark (typically 1 for player1,
 * -1 for player2) at the given position.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param mark The mark to place (1 for player1, -1 for player2)
 */
void Rules::place_mark(int position, int mark) {
    if (position >= 0 && position < BOARD_SIZE) {
        board_[position] = mark;
    }
}