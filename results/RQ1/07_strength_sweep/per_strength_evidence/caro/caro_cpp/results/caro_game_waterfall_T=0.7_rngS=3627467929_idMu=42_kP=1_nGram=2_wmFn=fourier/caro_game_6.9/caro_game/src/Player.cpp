#include "Player.h"
#include <vector>

bool Player::place_mark(int position, std::vector<int>& board) const {
    // Check if the position is valid (0-8)
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark (assuming player 1 uses 1 and player 2 uses 2)
    // Since this is a const function, we can't modify the player object
    // but we can modify the board which is passed by reference
    board[position] = 1; // For player 1, marks with 1
    
    return true;
}