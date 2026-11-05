#include "Rules.h"
#include <vector>
#include <array>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    return check_horizontal_win(board, player_id) ||
           check_vertical_win(board, player_id) ||
           check_diagonal_win(board, player_id);
}

bool Rules::is_draw(const std::array<std::array<int, 3>, 3>& board) const {
    // Check if the board is full (no empty cells)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board[i][j] == 0) {
                return false; // Found an empty cell
            }
        }
    }
    return true; // Board is full
}

bool Rules::check_horizontal_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] == player_id && board[i][1] == player_id && board[i][2] == player_id) {
            return true;
        }
    }
    return false;
}

bool Rules::check_vertical_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    for (int j = 0; j < 3; ++j) {
        if (board[0][j] == player_id && board[1][j] == player_id && board[2][j] == player_id) {
            return true;
        }
    }
    return false;
}

bool Rules::check_diagonal_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    // Check main diagonal (top-left to bottom-right)
    if (board[0][0] == player_id && board[1][1] == player_id && board[2][2] == player_id) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board[0][2] == player_id && board[1][1] == player_id && board[2][0] == player_id) {
        return true;
    }
    
    return false;
}