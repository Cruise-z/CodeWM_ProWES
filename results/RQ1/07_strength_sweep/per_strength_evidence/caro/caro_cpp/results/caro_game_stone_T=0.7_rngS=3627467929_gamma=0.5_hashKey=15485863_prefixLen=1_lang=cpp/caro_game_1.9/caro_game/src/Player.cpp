#include "Player.h"
#include <stdexcept>

// Constructor implementation
Player::Player() {
    // Initialize all marks to false (empty positions)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        marks[i] = false;
    }
}

// Destructor implementation
Player::~Player() {
    // No dynamic memory allocation, so nothing to clean up
}

// Place a mark at the specified position
void Player::place_mark(int position) {
    // Validate position range
    if (position < 0 || position >= BOARD_SIZE) {
        throw std::out_of_range("Position must be between 0 and " + 
                               std::to_string(BOARD_SIZE - 1));
    }
    
    // Place the mark (mark as true to indicate occupied)
    marks[position] = true;
}