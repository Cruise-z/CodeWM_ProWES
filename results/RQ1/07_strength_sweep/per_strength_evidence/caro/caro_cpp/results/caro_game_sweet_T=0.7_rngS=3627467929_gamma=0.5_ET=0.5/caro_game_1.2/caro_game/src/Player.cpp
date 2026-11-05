#include "Player.h"
#include <stdexcept>

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we'll just validate the position and return true
    if (position < 0 || position > 8) {
        return false;
    }
    
    // In a full implementation, this would actually update the game board
    // For this exercise, we're just validating the input
    return true;
}