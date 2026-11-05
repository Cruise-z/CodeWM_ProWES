#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
    return check_winner(board, 1) || check_winner(board, 2);
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if board is full (no empty spaces)
    return std::none_of(board.begin(), board.end(), [](int cell) {
        return cell == 0;
    }) && !check_win(board);
}

bool Rules::check_winner(const std::array<int, 9>& board, int player) const {
    // Define winning combinations (rows, columns, diagonals)
    const std::array<std::array<int, 3>, 8> wins = {{
        {{0, 1, 2}},  // Top row
        {{3, 4, 5}},  // Middle row
        {{6, 7, 8}},  // Bottom row
        {{0, 3, 6}},  // Left column
        {{1, 4, 7}},  // Middle column
        {{2, 5, 8}},  // Right column
        {{0, 4, 8}},  // Diagonal top-left to bottom-right
        {{2, 4, 6}}   // Diagonal top-right to bottom-left
    }};
    
    // Check each winning combination
    for (const auto& win : wins) {
        if (board[win[0]] == player && 
            board[win[1]] == player && 
            board[win[2]] == player) {
            return true;
        }
    }
    
    return false;
}