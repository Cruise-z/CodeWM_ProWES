#include "Player.h"
#include <vector>

bool Player::place_mark(std::vector<int>& board, int position) const {
    // Validate position
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Check if position is already taken
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark (assuming player ID 1 for X and 2 for O)
    board[position] = 1; // For simplicity, we're placing player 1's mark
    
    return true;
}