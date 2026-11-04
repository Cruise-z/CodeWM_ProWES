#include "Player.h"
#include <vector>

bool Player::place_mark(int position, std::vector<int>& board) {
    // Check if the position is valid (0-8)
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark (we don't need to know the player ID here,
    // as this function just places the mark)
    board[position] = 1; // Assuming player 1 places '1' marks
    
    return true;
}