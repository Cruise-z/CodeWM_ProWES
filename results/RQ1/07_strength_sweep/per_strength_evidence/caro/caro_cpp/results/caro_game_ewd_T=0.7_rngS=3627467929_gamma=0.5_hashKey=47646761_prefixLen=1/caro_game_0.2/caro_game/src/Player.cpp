#include "Player.h"
#include <vector>

// Player implementation
void Player::place_mark(int position) {
    // In a real implementation, this would store the position
    // For now, we'll just validate the position range
    if (position < 0 || position > 8) {
        return; // Invalid position, do nothing
    }
    // In a more complete implementation, we would store the mark position
    // For this exercise, we're just implementing the interface
}