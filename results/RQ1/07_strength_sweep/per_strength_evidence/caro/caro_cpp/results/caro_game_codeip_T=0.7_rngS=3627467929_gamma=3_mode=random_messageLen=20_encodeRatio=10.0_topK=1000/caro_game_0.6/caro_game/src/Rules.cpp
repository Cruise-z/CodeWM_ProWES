#include "Rules.h"
#include <algorithm>
#include <vector>

bool Rules::check_win(const std::vector<int>& player_marks, const std::vector<int>& opponent_marks) const {
    // Define all possible winning combinations in Tic Tac Toe
    const std::vector<std::vector<int>> winning_combinations = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // middle column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal from top-left to bottom-right
        {2, 4, 6}  // diagonal from top-right to bottom-left
    };

    // Check each winning combination
    for (const auto& combination : winning_combinations) {
        int count = 0;
        for (int position : combination) {
            // Check if this position is marked by the player
            if (std::find(player_marks.begin(), player_marks.end(), position) != player_marks.end()) {
                count++;
            }
        }
        // If all three positions in this combination are marked by the player, they win
        if (count == 3) {
            return true;
        }
    }

    // No winning combination found
    return false;
}