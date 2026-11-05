#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<int>& board) const {
    // Define winning combinations
    const std::vector<std::vector<int>> win_combinations = {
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
    for (const auto& combo : win_combinations) {
        int pos1 = combo[0];
        int pos2 = combo[1];
        int pos3 = combo[2];
        
        // Check if all three positions are occupied by the same player (non-zero)
        if (board[pos1] != 0 && 
            board[pos1] == board[pos2] && 
            board[pos2] == board[pos3]) {
            return true;
        }
    }
    
    return false;
}

bool Rules::is_draw(const std::vector<int>& board) const {
    // Check if the board is full (no zeros left)
    for (int cell : board) {
        if (cell == 0) {
            return false; // There's still an empty cell
        }
    }
    
    // Board is full, check if there's a win
    return !check_win(board);
}

bool Rules::is_valid_position(int position, const std::vector<int>& board) const {
    // Position must be within bounds [0, 8]
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Position must be empty (value is 0)
    return board[position] == 0;
}