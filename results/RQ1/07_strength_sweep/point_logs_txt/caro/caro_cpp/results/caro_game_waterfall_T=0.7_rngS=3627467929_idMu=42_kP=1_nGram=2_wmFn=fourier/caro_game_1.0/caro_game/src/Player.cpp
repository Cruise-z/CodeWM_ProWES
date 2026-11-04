#include "Player.h"
#include <vector>

bool Player::place_mark(std::vector<int>& board, int position) const {
    // Validate position
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Check if position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark (assuming player 1 uses 1 and player 2 uses 2)
    // This method doesn't know which player is making the move,
    // so it just places whatever value is passed in as the player_id
    // In a real implementation this would be handled by the Game class
    board[position] = 1; // Default to player 1 for now
    
    return true;
}