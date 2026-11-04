#include "Player.h"
#include <stdexcept>

void Player::place_mark(int position) {
    // In a real implementation, this would update the game board
    // For now, we'll just validate the position
    if (position < 0 || position > 8) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    // In a full implementation, this would place a mark on the board
    // For this exercise, we're just demonstrating the interface
}