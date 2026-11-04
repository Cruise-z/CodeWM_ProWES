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
    return is_winner(board, 1) || is_winner(board, 2);
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if board is full (no zeros left) and no winner
    auto is_full = std::find(board.begin(), board.end(), 0) == board.end();
    return is_full && !check_win(board);
}

int Rules::get_winner(const std::array<int, 9>& board) const {
    if (is_winner(board, 1)) {
        return 1;
    } else if (is_winner(board, 2)) {
        return 2;
    }
    return 0;
}

bool Rules::is_winner(const std::array<int, 9>& board, int player) const {
    // Check all winning combinations
    for (const auto& combination : WINNING_COMBINATIONS) {
        bool found = true;
        // Check if all positions in this combination belong to the player
        for (int pos : combination) {
            if (board[pos] != player) {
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