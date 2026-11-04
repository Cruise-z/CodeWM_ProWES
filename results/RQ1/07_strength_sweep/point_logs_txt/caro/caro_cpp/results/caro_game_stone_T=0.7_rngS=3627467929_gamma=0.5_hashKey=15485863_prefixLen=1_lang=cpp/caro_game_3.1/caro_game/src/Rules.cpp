#include "Rules.h"
#include <algorithm>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // Initialize the board with all positions unoccupied
    std::fill(board_, board_ + BOARD_SIZE, false);
}

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

/**
 * @brief Check if there is a winner on the board
 * 
 * Evaluates the current board state to determine if a player has won
 * by getting three of their marks in a row (horizontally, vertically,
 * or diagonally).
 * 
 * @return true if there is a winner
 * @return false if there is no winner yet
 */
bool Rules::check_win() const {
    // Define winning combinations (rows, columns, diagonals)
    const int winning_combinations[8][3] = {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal from top-left to bottom-right
        {2, 4, 6}   // Diagonal from top-right to bottom-left
    };
    
    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        // If all positions in this combination are occupied by the same player
        if (board_[combo[0]] && 
            board_[combo[0]] == board_[combo[1]] && 
            board_[combo[0]] == board_[combo[2]]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the game is a draw
 * 
 * Determines if all positions on the board are filled and there's no winner.
 * 
 * @return true if the game is a draw
 * @return false if the game is not a draw
 */
bool Rules::check_draw() const {
    // Check if all positions are occupied
    return std::all_of(board_, board_ + BOARD_SIZE, [](bool occupied) {
        return occupied;
    }) && !check_win();
}

/**
 * @brief Validate if a move at the given position is valid
 * 
 * Checks if placing a mark at the specified position is allowed
 * (i.e., position is within bounds and not already occupied).
 * 
 * @param position The position (0-8) to validate
 * @return true if the position is valid for a move
 * @return false if the position is invalid
 */
bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if position is already occupied
    return !board_[position];
}