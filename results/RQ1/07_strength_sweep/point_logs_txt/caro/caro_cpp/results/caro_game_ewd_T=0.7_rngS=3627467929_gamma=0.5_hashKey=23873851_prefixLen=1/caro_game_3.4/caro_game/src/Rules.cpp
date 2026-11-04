#include "Rules.h"
#include <algorithm>

const std::vector<std::vector<int>> Rules::WINNING_COMBINATIONS = {
    {0, 1, 2},  // Top row
    {3, 4, 5},  // Middle row
    {6, 7, 8},  // Bottom row
    {0, 3, 6},  // Left column
    {1, 4, 7},  // Middle column
    {2, 5, 8},  // Right column
    {0, 4, 8},  // Diagonal top-left to bottom-right
    {2, 4, 6}   // Diagonal top-right to bottom-left
};

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        int first = board[combination[0]];
        int second = board[combination[1]];
        int third = board[combination[2]];
        
        // If all three positions are occupied by the same player (1 or 2), we have a win
        if (first != 0 && first == second && second == third) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if the board is full (no zero positions left)
    return std::all_of(board.begin(), board.end(), [](int pos) { return pos != 0; });
}

int Rules::get_winner(const std::array<int, 9>& board) const {
    // Check each winning combination
    for (const auto& combination : WINNING_COMBINATIONS) {
        int first = board[combination[0]];
        int second = board[combination[1]];
        int third = board[combination[2]];
        
        // If all three positions are occupied by the same player (1 or 2), we have a winner
        if (first != 0 && first == second && second == third) {
            return first;  // Return the player number (1 or 2)
        }
    }
    
    return 0;  // No winner
}