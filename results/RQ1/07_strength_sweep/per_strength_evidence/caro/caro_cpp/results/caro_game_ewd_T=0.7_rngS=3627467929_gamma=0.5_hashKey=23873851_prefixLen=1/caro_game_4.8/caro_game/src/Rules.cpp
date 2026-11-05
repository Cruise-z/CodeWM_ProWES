#include "Rules.h"
#include <array>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
    return check_winner(board, 1) || check_winner(board, 2);
}

bool Rules::is_draw(const std::array<int, 9>& board) const {
    // Check if board is full (no zeros left)
    bool board_full = true;
    for (int i = 0; i < 9; ++i) {
        if (board[i] == 0) {
            board_full = false;
            break;
        }
    }
    
    // Return true if board is full and there's no winner
    return board_full && !check_win(board);
}

bool Rules::check_winner(const std::array<int, 9>& board, int player) const {
    // Define winning combinations
    const std::array<std::array<int, 3>, 8> win_combinations = {{
        {{0, 1, 2}}, // Top row
        {{3, 4, 5}}, // Middle row
        {{6, 7, 8}}, // Bottom row
        {{0, 3, 6}}, // Left column
        {{1, 4, 7}}, // Middle column
        {{2, 5, 8}}, // Right column
        {{0, 4, 8}}, // Diagonal \
        {{2, 4, 6}}  // Diagonal /
    }};
    
    // Check each winning combination
    for (const auto& combination : win_combinations) {
        // Check if all three positions in this combination belong to the same player
        if (board[combination[0]] == player && 
            board[combination[1]] == player && 
            board[combination[2]] == player) {
            return true;
        }
    }
    
    return false;
}