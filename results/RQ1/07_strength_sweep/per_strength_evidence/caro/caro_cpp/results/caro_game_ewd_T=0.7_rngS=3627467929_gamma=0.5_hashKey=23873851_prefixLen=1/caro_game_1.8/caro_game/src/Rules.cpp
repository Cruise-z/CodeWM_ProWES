#include "Rules.h"
#include <algorithm>

// Define the winning combinations (rows, columns, diagonals)
const std::array<std::array<int, 3>, 8> Rules::WINNING_COMBINATIONS = {{
    {{0, 1, 2}},  // Top row
    {{3, 4, 5}},  // Middle row
    {{6, 7, 8}},  // Bottom row
    {{0, 3, 6}},  // Left column
    {{1, 4, 7}},  // Middle column
    {{2, 5, 8}},  // Right column
    {{0, 4, 8}},  // Diagonal top-left to bottom-right
    {{2, 4, 6}}   // Diagonal top-right to bottom-left
}};

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        // Get the values at the three positions in this combination
        int val1 = board[combination[0]];
        int val2 = board[combination[1]];
        int val3 = board[combination[2]];
        
        // If all three positions have the same non-zero value, we have a win
        if (val1 != 0 && val1 == val2 && val1 == val3) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if the board is full (no zeros left)
    return std::none_of(board.begin(), board.end(), [](int cell) { return cell == 0; });
}

int Rules::get_winner(const std::array<int, 9>& board) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        // Get the values at the three positions in this combination
        int val1 = board[combination[0]];
        int val2 = board[combination[1]];
        int val3 = board[combination[2]];
        
        // If all three positions have the same non-zero value, we have a winner
        if (val1 != 0 && val1 == val2 && val1 == val3) {
            return val1;  // Return the player ID (1 or 2)
        }
    }
    
    return 0;  // No winner
}