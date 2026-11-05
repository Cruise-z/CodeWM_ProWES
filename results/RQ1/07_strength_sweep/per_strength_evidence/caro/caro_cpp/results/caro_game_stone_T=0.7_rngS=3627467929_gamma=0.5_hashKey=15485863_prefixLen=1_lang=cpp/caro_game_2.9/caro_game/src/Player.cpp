#include "Player.h"
#include "Rules.h"

Player::Player() {
    // Initialize all marks to false (no marks placed)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        marks_[i] = false;
    }
}

Player::~Player() {
    // Destructor implementation (empty in this case)
}

void Player::place_mark(int position) {
    // Validate position is within bounds
    if (position >= 0 && position < BOARD_SIZE) {
        marks_[position] = true;
    }
}