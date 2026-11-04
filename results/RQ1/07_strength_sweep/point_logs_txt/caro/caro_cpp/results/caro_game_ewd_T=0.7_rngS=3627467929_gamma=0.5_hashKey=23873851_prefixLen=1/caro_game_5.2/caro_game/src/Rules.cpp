#include "Rules.h"

Rules::Rules() {
    // Constructor implementation
}

Rules::~Rules() {
    // Destructor implementation
}

bool Rules::check_win(const std::array<int, 9>& board) const {
    return is_winner(board, 1) || is_winner(board, 2);
}

bool Rules::check_draw(const std::array<int, 9>& board) const {
    // Check if board is full (no zeros left)
    bool board_full = true;
    for (int i = 0; i < 9; i++) {
        if (board[i] == 0) {
            board_full = false;
            break;
        }
    }
    
    // Return true if board is full and there's no winner
    return board_full && !check_win(board);
}

bool Rules::is_winner(const std::array<int, 9>& board, int player) const {
    // Check all winning combinations
    // Rows
    if (board[0] == player && board[1] == player && board[2] == player) return true;
    if (board[3] == player && board[4] == player && board[5] == player) return true;
    if (board[6] == player && board[7] == player && board[8] == player) return true;
    
    // Columns
    if (board[0] == player && board[3] == player && board[6] == player) return true;
    if (board[1] == player && board[4] == player && board[7] == player) return true;
    if (board[2] == player && board[5] == player && board[8] == player) return true;
    
    // Diagonals
    if (board[0] == player && board[4] == player && board[8] == player) return true;
    if (board[2] == player && board[4] == player && board[6] == player) return true;
    
    return false;
}