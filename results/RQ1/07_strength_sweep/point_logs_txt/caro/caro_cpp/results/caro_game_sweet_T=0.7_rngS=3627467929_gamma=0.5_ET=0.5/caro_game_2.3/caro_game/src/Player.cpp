#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // Validate position range
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a full implementation, this would store the mark position
    // For now, we just validate and acknowledge the action
}