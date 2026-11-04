#include "Player.h"
#include <stdexcept>

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we'll just validate the position and return true
    if (position < 0 || position > 8) {
        return false;
    }
    
    // In a more complete implementation, we would actually update the board state
    // Here we're just simulating a valid move
    return true;
}