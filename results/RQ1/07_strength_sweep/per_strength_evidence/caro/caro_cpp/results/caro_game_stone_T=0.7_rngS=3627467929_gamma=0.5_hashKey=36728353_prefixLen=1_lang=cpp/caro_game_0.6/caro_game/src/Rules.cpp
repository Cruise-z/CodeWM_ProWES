#include "Rules.h"
#include <algorithm>
#include <vector>

// Define winning combinations (rows, columns, diagonals)
const std::vector<std::vector<int>> Rules::WINNING_COMBINATIONS = {
    {0, 1, 2},  // Top row
    {3, 4, 5},  // Middle row
    {6, 7, 8},  // Bottom row
    {0, 3, 6},  // Left column
    {1, 4, 7},  // Middle column
    {2, 5, 8},  // Right column
    {0, 4, 8},  // Diagonal from top-left to bottom-right
    {2, 4, 6}   // Diagonal from top-right to bottom-left
};

bool Rules::check_win(const std::vector<int>& board_state) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        // Get the positions for this combination
        int pos1 = combination[0];
        int pos2 = combination[1];
        int pos3 = combination[2];
        
        // Check if all three positions have the same value (and are not empty)
        if (pos1 >= 0 && pos1 < static_cast<int>(board_state.size()) &&
            pos2 >= 0 && pos2 < static_cast<int>(board_state.size()) &&
            pos3 >= 0 && pos3 < static_cast<int>(board_state.size())) {
            
            // If all three positions have the same non-zero value, we have a winner
            if (board_state[pos1] != 0 && 
                board_state[pos1] == board_state[pos2] && 
                board_state[pos1] == board_state[pos3]) {
                return true;
            }
        }
    }
    
    return false;
}

bool Rules::is_draw(const std::vector<int>& board_state) const {
    // Check if the board is full (no zeros left)
    return std::find(board_state.begin(), board_state.end(), 0) == board_state.end();
}

bool Rules::is_valid_move(int position, const std::vector<int>& board_state) const {
    // Check if position is within bounds
    if (position < 0 || position >= static_cast<int>(board_state.size())) {
        return false;
    }
    
    // Check if position is already occupied
    return board_state[position] == 0;
}