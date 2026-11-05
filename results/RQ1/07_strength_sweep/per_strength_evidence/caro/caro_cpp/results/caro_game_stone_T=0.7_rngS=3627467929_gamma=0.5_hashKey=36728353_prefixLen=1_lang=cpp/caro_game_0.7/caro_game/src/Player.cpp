#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

void Player::place_mark(int position) {
    // Validate position is within board bounds
    if (position >= 0 && position < 9) {
        marks_[position] = true;
    }
}