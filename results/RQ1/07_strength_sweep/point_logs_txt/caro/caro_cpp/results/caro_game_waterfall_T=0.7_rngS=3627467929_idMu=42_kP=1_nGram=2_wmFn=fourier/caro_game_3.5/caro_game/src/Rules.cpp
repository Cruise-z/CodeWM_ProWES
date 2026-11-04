#include "Rules.h"
#include <vector>

bool Rules::check_win(const std::vector<int>& board) const {
    // Define winning combinations (rows, columns, diagonals)
    const std::vector<std::vector<int>> win_combinations = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
        {0, 4, 8}, {2, 4, 6}             // diagonals
    };
    
    // Check each winning combination
    for (const auto& combo : win_combinations) {
        int first = board[combo[0]];
        if (first != 0 && first == board[combo[1]] && first == board[combo[2]]) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if the board is full (no zeros left)
    for (int cell : board) {
        if (cell == 0) {
            return false;
        }
    }
    
    // Board is full, check if there's a winner
    // If there's no winner, it's a draw
    return !check_win(board);
}

bool Rules::is_valid_position(int position) const {
    return position >= 0 && position < 9;
}