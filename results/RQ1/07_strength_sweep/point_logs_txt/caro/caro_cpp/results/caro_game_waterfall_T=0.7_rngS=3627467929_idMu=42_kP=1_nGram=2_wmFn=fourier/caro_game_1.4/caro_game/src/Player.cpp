#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a real implementation, this would involve more complex logic
    // For now, we'll just validate the position range
    if (position < 0 || position > 8) {
        return false;
    }
    
    // In a full implementation, this would actually place a mark on the board
    // For this exercise, we're just validating the input
    return true;
}