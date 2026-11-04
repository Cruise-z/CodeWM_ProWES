#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // Validate position range
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a real implementation, this would store the position
    // For now, we'll just validate and do nothing
    // This could be extended to track moves or update game state
}