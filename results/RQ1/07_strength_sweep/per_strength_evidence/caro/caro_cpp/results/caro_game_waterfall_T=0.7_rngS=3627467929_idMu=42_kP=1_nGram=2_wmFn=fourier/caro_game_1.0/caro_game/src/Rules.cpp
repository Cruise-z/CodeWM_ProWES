#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Define winning combinations (rows, columns, diagonals)
    const std::vector<std::vector<int>> winning_combinations = {
        {0, 1, 2}, // Top row
        {3, 4, 5}, // Middle row
        {6, 7, 8}, // Bottom row
        {0, 3, 6}, // Left column
        {1, 4, 7}, // Middle column
        {2, 5, 8}, // Right column
        {0, 4, 8}, // Diagonal top-left to bottom-right
        {2, 4, 6}  // Diagonal top-right to bottom-left
    };
    
    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        bool has_won = true;
        for (int position : combo) {
            if (board[position] != player_id) {
                has_won = false;
                break;
            }
        }
        if (has_won) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if the board is full (no empty spaces)
    for (int cell : board) {
        if (cell == 0) {
            return false; // Found an empty space, game is not a draw
        }
    }
    
    // Board is full, check if there's a winner
    // If there's no winner, it's a draw
    return !check_win(board, 1) && !check_win(board, 2);
}