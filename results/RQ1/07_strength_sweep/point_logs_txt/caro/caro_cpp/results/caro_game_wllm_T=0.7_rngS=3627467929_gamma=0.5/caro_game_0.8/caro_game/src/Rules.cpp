#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<int>& board) const {
    // Define winning combinations (rows, columns, diagonals)
    const std::vector<std::vector<int>> winning_combinations = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // center column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal from top-left to bottom-right
        {2, 4, 6}  // diagonal from top-right to bottom-left
    };
    
    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        int first = board[combo[0]];
        int second = board[combo[1]];
        int third = board[combo[2]];
        
        // If all three positions in the combo are occupied by the same player (not 0),
        // then that player has won
        if (first != 0 && first == second && second == third) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if the board is full (no empty cells)
    for (int cell : board) {
        if (cell == 0) {
            return false; // Found an empty cell, game is not a draw yet
        }
    }
    
    // Board is full, check if there's a winner
    // If there's no winner, it's a draw
    return !check_win(board);
}

bool Rules::is_valid_move(int position, const std::vector<int>& board) const {
    // Position must be within valid range [0, 8]
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Cell at the given position must be empty (0 means empty)
    return board[position] == 0;
}