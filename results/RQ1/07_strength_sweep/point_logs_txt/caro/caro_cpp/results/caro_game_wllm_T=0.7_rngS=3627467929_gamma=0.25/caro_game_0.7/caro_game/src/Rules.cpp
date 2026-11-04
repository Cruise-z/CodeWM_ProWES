#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::vector<int8_t>& board) const {
    // Check all winning combinations
    for (const auto& combination : WINNING_COMBINATIONS) {
        int8_t first = board[combination[0]];
        int8_t second = board[combination[1]];
        int8_t third = board[combination[2]];
        
        // If all three positions have the same non-zero value, we have a win
        if (first != 0 && first == second && second == third) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_draw(const std::vector<int8_t>& board) const {
    // Check if the board is full (no zeros left)
    return std::none_of(board.begin(), board.end(), [](int8_t cell) {
        return cell == 0;
    });
}

bool Rules::is_valid_move(const std::vector<int8_t>& board, int position) const {
    // Position must be within valid range [0, BOARD_SIZE)
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Cell at position must be empty (0)
    return board[position] == 0;
}