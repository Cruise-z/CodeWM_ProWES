#include "Rules.h"
#include <vector>

// Static member initialization
std::vector<int> Rules::board_state = std::vector<int>(9, 0);

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_state[i] != 0 && 
            board_state[i] == board_state[i+1] && 
            board_state[i] == board_state[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board_state[i] != 0 && 
            board_state[i] == board_state[i+3] && 
            board_state[i] == board_state[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board_state[0] != 0 && 
        board_state[0] == board_state[4] && 
        board_state[0] == board_state[8]) {
        return true;
    }
    
    if (board_state[2] != 0 && 
        board_state[2] == board_state[4] && 
        board_state[2] == board_state[6]) {
        return true;
    }
    
    return false;
}