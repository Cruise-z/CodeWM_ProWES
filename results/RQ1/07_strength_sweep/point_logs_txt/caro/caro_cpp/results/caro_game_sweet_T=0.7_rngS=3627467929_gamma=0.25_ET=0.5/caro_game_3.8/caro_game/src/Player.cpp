#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // In a complete implementation, this would place a mark on the board
    // For now, we'll just validate the position and do nothing else
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    // In a real implementation, this would store the position 
    // and potentially update the game board state
}