#include "Player.h"

Player::Player() : mark_('X') {}

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we'll just return true to indicate success
    // Position validation would be added in a complete implementation
    return true;
}

char Player::get_mark() const {
    return mark_;
}