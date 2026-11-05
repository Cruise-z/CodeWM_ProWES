#include "Rules.h"
#include <algorithm>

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

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int>& marks) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        bool found = true;
        // Check if all positions in this combination are marked by the player
        for (int position : combination) {
            if (std::find(marks.begin(), marks.end(), position) == marks.end()) {
                found = false;
                break;
            }
        }
        if (found) {
            return true;
        }
    }
    return false;
}