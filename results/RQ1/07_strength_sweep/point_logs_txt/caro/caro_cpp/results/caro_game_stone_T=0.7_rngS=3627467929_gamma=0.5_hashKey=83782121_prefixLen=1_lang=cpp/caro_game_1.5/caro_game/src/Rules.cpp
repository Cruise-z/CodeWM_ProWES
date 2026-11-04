#include "Rules.h"
#include <vector>
#include <algorithm>

// Static member to track the board state
static std::vector<int> board_state(9, -1); // Initialize with -1 (empty cells)

bool Rules::check_win() const {
    // Define winning combinations (rows, columns, diagonals)
    const std::vector<std::vector<int>> win_combinations = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
        {0, 4, 8}, {2, 4, 6}             // diagonals
    };
    
    // Check each winning combination
    for (const auto& combo : win_combinations) {
        int first = board_state[combo[0]];
        if (first != -1 && first == board_state[combo[1]] && first == board_state[combo[2]]) {
            return true; // Win found
        }
    }
    
    return false; // No win found
}