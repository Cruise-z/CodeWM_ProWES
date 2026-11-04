#include "Rules.h"
#include <cstring>

Rules::Rules() {
    // Initialize the board with empty spaces
    std::memset(board_, ' ', BOARD_SIZE);
}

Rules::~Rules() {
    // Destructor implementation
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < BOARD_SIZE; i += 3) {
        if (board_[i] != ' ' && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board_[i] != ' ' && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] != ' ' && board_[0] == board_[4] && board_[0] == board_[8]) {
        return true;
    }
    if (board_[2] != ' ' && board_[2] == board_[4] && board_[2] == board_[6]) {
        return true;
    }

    return false;
}

bool Rules::is_draw() const {
    // Check if all positions are filled and there's no winner
    if (!check_win()) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board_[i] == ' ') {
                return false; // There's still an empty position
            }
        }
        return true; // All positions filled and no winner
    }
    return false; // There's a winner
}

bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= BOARD_SIZE) {
        return false;
    }
    
    // Check if position is already occupied
    return board_[position] == ' ';
}

const char* Rules::get_board_state() const {
    return board_;
}

bool Rules::place_mark(int position, char mark) {
    // Validate the move first
    if (!is_valid_move(position)) {
        return false;
    }
    
    // Place the mark on the board
    board_[position] = mark;
    return true;
}