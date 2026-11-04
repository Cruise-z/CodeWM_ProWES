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
    
    // Place the mark (assuming player 1 uses 1 and player 2 uses 2)
    // This method doesn't know the player ID, so we'll just mark the position as occupied
    // In a real implementation, this might be called with a specific player ID
    board[position] = 1; // Default to player 1's mark
    
    return true;
}