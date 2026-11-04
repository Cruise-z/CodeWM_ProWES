#include "Player.h"
#include <vector>

bool Player::place_mark(std::vector<int>& board, int position) {
    // Check if the position is valid (between 0 and 8)
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark (we don't need to know the player ID here,
    // as this function just places a mark at the specified position)
    // The player ID will be handled by the Game class
    board[position] = 1; // Default to player 1's mark
    
    return true;
}