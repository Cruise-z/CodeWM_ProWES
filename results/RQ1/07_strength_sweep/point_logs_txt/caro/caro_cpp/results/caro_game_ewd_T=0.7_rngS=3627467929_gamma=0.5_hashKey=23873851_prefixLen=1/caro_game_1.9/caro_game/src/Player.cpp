#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

void Player::place_mark(int position) {
    // In a more complete implementation, this would place a mark on the board
    // For now, we just acknowledge the action
    (void)position; // Suppress unused parameter warning
}