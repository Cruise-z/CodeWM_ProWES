#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // Validate position is within valid range (0-8)
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a more complete implementation, this would place a mark on the board
    // For now, we'll just validate the input and do nothing else
    // This is a placeholder implementation that satisfies the interface
}