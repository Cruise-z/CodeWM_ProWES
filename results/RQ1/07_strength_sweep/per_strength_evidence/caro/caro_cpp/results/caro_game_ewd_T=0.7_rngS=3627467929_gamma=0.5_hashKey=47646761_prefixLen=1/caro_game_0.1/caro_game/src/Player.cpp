#include "Player.h"
#include <iostream>

Player::Player() {
    // Constructor implementation
}

Player::~Player() = default;

void Player::place_mark(int position) {
    // Placeholder implementation - in a real game this might store the position
    // or perform some action when a mark is placed
    std::cout << "Player placed mark at position: " << position << std::endl;
}