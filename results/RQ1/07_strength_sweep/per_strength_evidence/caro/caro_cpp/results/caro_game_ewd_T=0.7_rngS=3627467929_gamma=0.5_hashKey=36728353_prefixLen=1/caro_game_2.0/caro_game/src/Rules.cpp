#include "Rules.h"

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
        return true;
    }
    if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() const {
    // Check if all positions are filled
    for (int i = 0; i < 9; i++) {
        if (board[i] == 0) {
            return false;
        }
    }
    return true;
}

bool Rules::is_valid_move(int position) const {
    // Check if position is within valid range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    return true;
}

void Rules::make_move(int position, int player_id) {
    if (is_valid_move(position) && (player_id == 1 || player_id == 2)) {
        board[position] = player_id;
        // Switch player turn
        current_player = (current_player == 1) ? 2 : 1;
    }
}

void Rules::reset() {
    // Reset board to empty state
    for (int i = 0; i < 9; i++) {
        board[i] = 0;
    }
    // Reset current player to player 1
    current_player = 1;
}