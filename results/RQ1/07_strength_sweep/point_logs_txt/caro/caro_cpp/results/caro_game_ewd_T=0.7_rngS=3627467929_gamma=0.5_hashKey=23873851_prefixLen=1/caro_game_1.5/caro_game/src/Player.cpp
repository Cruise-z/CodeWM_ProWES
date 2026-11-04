#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // Validate position range
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a real implementation, this would record the move
    // For now, we'll just validate the input
    // The actual game state management would be handled by the Rules class
}