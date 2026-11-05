#include "Player.h"
#include <stdexcept>

Player::Player() {
    // Initialize all marks to false (empty positions)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        marks[i] = false;
    }
}

Player::~Player() {
    // Destructor implementation (if needed)
}

void Player::place_mark(int position) {
    // Validate position
    if (position < 0 || position >= BOARD_SIZE) {
        throw std::out_of_range("Position must be between 0 and " + 
                               std::to_string(BOARD_SIZE - 1));
    }
    
    // Place the mark at the specified position
    marks[position] = true;
}