#include "Tank.h"

// Constructor implementation
Tank::Tank() : position_{0, 0} {}

// Destructor implementation
Tank::~Tank() = default;

// Move the tank to a new position
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

// Get the current position of the tank
Position Tank::get_position() const {
    return position_;
}

// Fire a projectile from the tank's current position
Projectile* Tank::fire() {
    return new Projectile(position_.x, position_.y);
}