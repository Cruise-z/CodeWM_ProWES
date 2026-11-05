#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    initialize_board();
}

Rules::~Rules() = default;

void Rules::initialize_board() {
    std::fill(board_, board_ + BOARD_SIZE, 0);
}

bool Rules::check_win() const {
    return check_rows() || check_columns() || check_diagonals();
}

bool Rules::check_rows() const {
    for (int i = 0; i < 3; ++i) {
        int row_start = i * 3;
        if (board_[row_start] != 0 && 
            board_[row_start] == board_[row_start + 1] && 
            board_[row_start] == board_[row_start + 2]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_columns() const {
    for (int i = 0; i < 3; ++i) {
        if (board_[i] != 0 && 
            board_[i] == board_[i + 3] && 
            board_[i] == board_[i + 6]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_diagonals() const {
    // Check main diagonal (top-left to bottom-right)
    if (board_[0] != 0 && 
        board_[0] == board_[4] && 
        board_[0] == board_[8]) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board_[2] != 0 && 
        board_[2] == board_[4] && 
        board_[2] == board_[6]) {
        return true;
    }
    
    return false;
}