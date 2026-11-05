#include "Player.h"
#include <stdexcept>

// Default constructor
Player::Player() = default;

// Destructor
Player::~Player() = default;

// Place a mark at the specified position
// Position should be between 0 and 8 (inclusive) representing board positions
void Player::place_mark(int position) {
    // Validate the position is within the valid range [0, 8]
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8 inclusive");
    }
    
    // In a more complete implementation, this would place a mark on the board
    // For now, we just validate the input
}