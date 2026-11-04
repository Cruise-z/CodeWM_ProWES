#include "Rules.h"
#include <vector>
#include <algorithm>

// Static member to track board state
static std::vector<int> board_state(9, -1); // Initialize with -1 (empty cells)

bool Rules::check_win() const {
    // Define winning combinations (rows, columns, diagonals)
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
        int first = board_state[combo[0]];
        int second = board_state[combo[1]];
        int third = board_state[combo[2]];
        
        // If all three positions are occupied by the same player (0 or 1)
        if (first != -1 && first == second && second == third) {
            return true; // Win condition met
        }
    }
    
    return false; // No win condition found
}