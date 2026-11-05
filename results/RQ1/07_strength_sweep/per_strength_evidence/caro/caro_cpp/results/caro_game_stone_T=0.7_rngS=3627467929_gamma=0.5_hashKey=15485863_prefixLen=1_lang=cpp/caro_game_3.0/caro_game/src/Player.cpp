#include "Player.h"
#include "Rules.h"

// Constructor implementation
Player::Player() {
    // Initialize all marks to false (no marks placed)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        marks_[i] = false;
    }
}

// Destructor implementation
Player::~Player() {
    // No dynamic memory to clean up, but kept for consistency
}

// Place a mark at the specified position
void Player::place_mark(int position) {
    // Validate the position is within the valid range
    if (position >= 0 && position < BOARD_SIZE) {
        marks_[position] = true;
    }
}