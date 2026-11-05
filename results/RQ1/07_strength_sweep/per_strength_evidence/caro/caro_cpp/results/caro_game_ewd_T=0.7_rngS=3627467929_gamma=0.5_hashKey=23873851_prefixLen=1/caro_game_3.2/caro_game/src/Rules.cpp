#include "Rules.h"
#include <vector>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board, int player) const {
    // Define all winning combinations: rows, columns, and diagonals
    const std::vector<std::vector<int>> winning_lines = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // center column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal top-left to bottom-right
        {2, 4, 6}  // diagonal top-right to bottom-left
    };
    
    // Check each winning line
    for (const auto& line : winning_lines) {
        if (check_line(board, line, player)) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if the board is full (no empty positions left)
    for (int i = 0; i < 9; i++) {
        if (board[i] == 0) {
            return false; // Found an empty position, game is not a draw yet
        }
    }
    
    // Board is full, check if there's a winner
    // If there's no winner, it's a draw
    return true;
}

bool Rules::is_valid_move(const std::array<int, 9>& board, int position) const {
    // Check if position is within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    return board[position] == 0;
}

bool Rules::check_line(const std::array<int, 9>& board, const std::vector<int>& line_indices, int player) const {
    // Check if all positions in the line belong to the same player
    for (int index : line_indices) {
        if (board[index] != player) {
            return false;
        }
    }
    
    return true;
}