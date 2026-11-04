#include "Player.h"

Player::Player() {
    // Initialize all marks to false (empty position)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        marks_[i] = false;
    }
}

Player::~Player() = default;

void Player::place_mark(int position) {
    // Validate position is within board bounds
    if (position >= 0 && position < BOARD_SIZE) {
        marks_[position] = true;
    }
}