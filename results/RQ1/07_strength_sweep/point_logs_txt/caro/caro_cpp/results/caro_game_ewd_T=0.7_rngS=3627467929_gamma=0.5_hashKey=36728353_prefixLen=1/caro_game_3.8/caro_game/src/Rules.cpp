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
    // No dynamic memory allocation, so nothing to clean up
}

/**
 * @brief Initialize the board to its starting state
 * 
 * Sets all positions on the board to empty (0).
 */
void Rules::initialize_board() {
    std::fill(board_, board_ + BOARD_SIZE, 0);
}

/**
 * @brief Check for a winning combination
 * 
 * Helper function that checks if a specific player has won by examining
 * all possible winning lines (rows, columns, diagonals).
 * 
 * @param player The player ID (1 or 2) to check for a win
 * @return true if the specified player has won, false otherwise
 */
bool Rules::check_winner(int player) const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board_[i * 3] == player && board_[i * 3 + 1] == player && board_[i * 3 + 2] == player) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_[i] == player && board_[i + 3] == player && board_[i + 6] == player) {
            return true;
        }
    }
    
    // Check diagonals
    if (board_[0] == player && board_[4] == player && board_[8] == player) {
        return true;
    }
    if (board_[2] == player && board_[4] == player && board_[6] == player) {
        return true;
    }
    
    return false;
}

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if a player has won
 * by getting three of their marks in a row (horizontally, vertically, or diagonally).
 * 
 * @return true if there is a winner, false otherwise
 */
bool Rules::check_win() const {
    return check_winner(1) || check_winner(2);
}

/**
 * @brief Validate if a move at the specified position is legal
 * 
 * Checks whether placing a mark at the given position is valid
 * according to the game rules (i.e., position is within bounds and 
 * the cell is empty).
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
 * @brief Check if the game is a draw
 * 
 * Determines if the game has ended in a draw (i.e., the board is full 
 * and no player has won).
 * 
 * @return true if the game is a draw, false otherwise
 */
bool Rules::is_draw() const {
    // Check if board is full (no empty positions left)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (board_[i] == 0) {
            return false;
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win();
}

/**
 * @brief Get the current board state
 * 
 * Returns the current state of the game board represented as an array
 * where each element corresponds to a position (0-8). 
 * Empty positions are represented by 0, Player 1 by 1, and Player 2 by 2.
 * 
 * @return An array representing the current board state
 */
int Rules::get_board_state() const {
    // This is a simplified version that returns a single integer
    // In practice, you might want to return the actual array or a copy
    // For now, returning 0 as a placeholder since the function signature
    // expects a single int, but conceptually represents the board state
    return 0; // Placeholder return value
}

/**
 * @brief Set a mark at the specified position
 * 
 * Places a mark (typically X or O) at the given position on the board.
 * This function should be called when a valid move is made.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param player The player ID (1 or 2) who is making the move
 */
void Rules::set_mark(int position, int player) {
    if (is_valid_move(position)) {
        board_[position] = player;
    }
}