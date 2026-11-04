#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    initialize_board();
}

Rules::~Rules() = default;

void Rules::initialize_board() {
    std::fill(board_, board_ + BOARD_SIZE, ' ');
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_[i] != ' ' && 
            board_[i] == board_[i+1] && 
            board_[i] == board_[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board_[i] != ' ' && 
            board_[i] == board_[i+3] && 
            board_[i] == board_[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] != ' ' && 
        board_[0] == board_[4] && 
        board_[0] == board_[8]) {
        return true;
    }
    
    if (board_[2] != ' ' && 
        board_[2] == board_[4] && 
        board_[2] == board_[6]) {
        return true;
    }

    return false;
}

bool Rules::check_winner(char player_id) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_[i] == player_id && 
            board_[i+1] == player_id && 
            board_[i+2] == player_id) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board_[i] == player_id && 
            board_[i+3] == player_id && 
            board_[i+6] == player_id) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0] == player_id && 
        board_[4] == player_id && 
        board_[8] == player_id) {
        return true;
    }
    
    if (board_[2] == player_id && 
        board_[4] == player_id && 
        board_[6] == player_id) {
        return true;
    }

    return false;
}