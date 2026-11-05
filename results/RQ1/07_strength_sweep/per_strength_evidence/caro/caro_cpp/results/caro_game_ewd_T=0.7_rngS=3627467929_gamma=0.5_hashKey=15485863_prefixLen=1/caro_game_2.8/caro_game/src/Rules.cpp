#include "Rules.h"

Rules::Rules() {
    // Initialize the board with all zeros (empty cells)
    for (int i = 0; i < 9; ++i) {
        board_[i] = 0;
    }
}

Rules::~Rules() = default;

bool Rules::check_win() const {
    // Check all possible winning combinations
    // Rows
    if (board_[0] != 0 && board_[0] == board_[1] && board_[1] == board_[2]) {
        return true;
    }
    if (board_[3] != 0 && board_[3] == board_[4] && board_[4] == board_[5]) {
        return true;
    }
    if (board_[6] != 0 && board_[6] == board_[7] && board_[7] == board_[8]) {
        return true;
    }
    
    // Columns
    if (board_[0] != 0 && board_[0] == board_[3] && board_[3] == board_[6]) {
        return true;
    }
    if (board_[1] != 0 && board_[1] == board_[4] && board_[4] == board_[7]) {
        return true;
    }
    if (board_[2] != 0 && board_[2] == board_[5] && board_[5] == board_[8]) {
        return true;
    }
    
    // Diagonals
    if (board_[0] != 0 && board_[0] == board_[4] && board_[4] == board_[8]) {
        return true;
    }
    if (board_[2] != 0 && board_[2] == board_[4] && board_[4] == board_[6]) {
        return true;
    }
    
    return false;
}

bool Rules::check_win_for_player(int player_id) const {
    // Validate player ID
    if (player_id != 1 && player_id != 2) {
        return false;
    }
    
    // Check all possible winning combinations for the specified player
    // Rows
    if (board_[0] == player_id && board_[1] == player_id && board_[2] == player_id) {
        return true;
    }
    if (board_[3] == player_id && board_[4] == player_id && board_[5] == player_id) {
        return true;
    }
    if (board_[6] == player_id && board_[7] == player_id && board_[8] == player_id) {
        return true;
    }
    
    // Columns
    if (board_[0] == player_id && board_[3] == player_id && board_[6] == player_id) {
        return true;
    }
    if (board_[1] == player_id && board_[4] == player_id && board_[7] == player_id) {
        return true;
    }
    if (board_[2] == player_id && board_[5] == player_id && board_[8] == player_id) {
        return true;
    }
    
    // Diagonals
    if (board_[0] == player_id && board_[4] == player_id && board_[8] == player_id) {
        return true;
    }
    if (board_[2] == player_id && board_[4] == player_id && board_[6] == player_id) {
        return true;
    }
    
    return false;
}