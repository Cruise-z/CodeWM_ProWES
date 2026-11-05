#include "Tank.h"
#include <iostream>

Tank::Tank() : x_(0), y_(0), is_alive_(true), cooldown_timer_(0) {
    std::cout << "Tank created at position (" << x_ << ", " << y_ << ")" << std::endl;
}

Tank::~Tank() {
    std::cout << "Tank destroyed" << std::endl;
}

void Tank::move() {
    if (is_alive_) {
        // Simple movement logic - move right by 1 unit
        x_ += 1;
        std::cout << "Tank moved to position (" << x_ << ", " << y_ << ")" << std::endl;
    }
}

bool Tank::fire() {
    if (is_alive_ && cooldown_timer_ <= 0) {
        std::cout << "Tank fired a projectile" << std::endl;
        // Reset cooldown timer (e.g., 3 turns cooldown)
        cooldown_timer_ = 3;
        return true;
    }
    return false;
}