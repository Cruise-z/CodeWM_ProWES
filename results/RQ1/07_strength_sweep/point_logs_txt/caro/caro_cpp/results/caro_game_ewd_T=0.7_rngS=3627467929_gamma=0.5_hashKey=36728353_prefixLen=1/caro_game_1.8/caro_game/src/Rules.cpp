#include "Rules.h"
#include <array>
#include <algorithm>

/**
 * @brief Check if there is a winner in the current game state
 * 
 * Evaluates the current board state to determine if any player has won
 * by getting three of their marks in a row (horizontally, vertically, or diagonally).
 * 
 * @return true if there is a winner, false otherwise
 */
bool Rules::check_win() {
    // Define winning combinations: rows, columns, and diagonals
    const std::array<std::array<int, 3>, 8> winning_combinations = {{
        {{0, 1, 2}}, {{3, 4, 5}}, {{6, 7, 8}}, // Rows
        {{0, 3, 6}}, {{1, 4, 7}}, {{2, 5, 8}}, // Columns
        {{0, 4, 8}}, {{2, 4, 6}}              // Diagonals
    }};
    
    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        char first_mark = board_[combo[0]];
        if (first_mark != ' ' && 
            first_mark == board_[combo[1]] && 
            first_mark == board_[combo[2]]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the game is a draw
 * 
 * Determines if the game has ended in a draw (i.e., the board is full
 * and no player has won).
 * 
 * @return true if the game is a draw, false otherwise
 */
bool Rules::is_draw() {
    // Check if all positions are filled and there's no winner
    return !check_win() && std::all_of(board_.begin(), board_.end(), 
                                       [](char c) { return c != ' '; });
}

/**
 * @brief Check if a move is valid
 * 
 * Validates whether placing a mark at the specified position is allowed
 * according to the current game state.
 * 
 * @param position The position (0-8) to check for validity
 * @return true if the move is valid, false otherwise
 */
bool Rules::is_valid_move(int position) {
    // Position must be within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Position must be empty
    return board_[position] == ' ';
}

/**
 * @brief Get the current board state
 * 
 * Returns the current state of the game board represented as an array
 * where each element corresponds to a position on the board.
 * 
 * @return An array representing the current board state
 */
char Rules::get_board_state()[9] {
    return board_;
}

/**
 * @brief Make a move on the board
 * 
 * Places a mark (typically 'X' or 'O') at the specified position
 * if the move is valid.
 * 
 * @param position The position (0-8) where the mark should be placed
 * @param mark The mark to place ('X' or 'O')
 * @return true if the move was successfully made, false otherwise
 */
bool Rules::make_move(int position, char mark) {
    if (!is_valid_move(position)) {
        return false;
    }
    
    board_[position] = mark;
    return true;
}