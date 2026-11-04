#include "Player.h"
#include <iostream>

Player::Player() {
    // Constructor implementation
}

Player::~Player() = default;

void Player::place_mark(int position) {
    std::cout << "Player placed mark at position " << position << std::endl;
}