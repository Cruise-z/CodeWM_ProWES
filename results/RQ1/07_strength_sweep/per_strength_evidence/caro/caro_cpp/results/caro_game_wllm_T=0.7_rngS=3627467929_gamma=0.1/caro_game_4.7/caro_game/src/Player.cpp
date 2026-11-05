#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // Validate position is within valid range (0-8)
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a full implementation, this would store the position
    // For now, we'll just acknowledge the action
    // In a real game, we'd track positions on a board
}