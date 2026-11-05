#include "Rules.h"

Rules::Rules() {
    // Initialize the board with zeros (empty cells)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            board_[i][j] = 0;
        }
    }
}

Rules::~Rules() = default;

bool Rules::check_win() const {
    return check_rows() || check_columns() || check_diagonals();
}

bool Rules::check_rows() const {
    for (int i = 0; i < 3; ++i) {
        if (board_[i][0] != 0 && 
            board_[i][0] == board_[i][1] && 
            board_[i][1] == board_[i][2]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_columns() const {
    for (int j = 0; j < 3; ++j) {
        if (board_[0][j] != 0 && 
            board_[0][j] == board_[1][j] && 
            board_[1][j] == board_[2][j]) {
            return true;
        }
    }
    return false;
}

bool Rules::check_diagonals() const {
    // Check main diagonal (top-left to bottom-right)
    if (board_[0][0] != 0 && 
        board_[0][0] == board_[1][1] && 
        board_[1][1] == board_[2][2]) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board_[0][2] != 0 && 
        board_[0][2] == board_[1][1] && 
        board_[1][1] == board_[2][0]) {
        return true;
    }
    
    return false;
}