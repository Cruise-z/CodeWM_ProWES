#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    initialize_board();
}

Rules::~Rules() = default;

void Rules::initialize_board() {
    // Initialize the 3x3 board with all zeros (empty cells)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            board_[i][j] = 0;
        }
    }
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board_[i][0] != 0 && board_[i][0] == board_[i][1] && board_[i][1] == board_[i][2]) {
            return true;
        }
    }

    // Check columns
    for (int j = 0; j < 3; ++j) {
        if (board_[0][j] != 0 && board_[0][j] == board_[1][j] && board_[1][j] == board_[2][j]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0][0] != 0 && board_[0][0] == board_[1][1] && board_[1][1] == board_[2][2]) {
        return true;
    }
    
    if (board_[0][2] != 0 && board_[0][2] == board_[1][1] && board_[1][1] == board_[2][0]) {
        return true;
    }

    // No win condition found
    return false;
}