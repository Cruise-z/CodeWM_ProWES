#include "Tank.h"
#include "Projectile.h"

// Constructor initializes the tank at position 0
Tank::Tank() : position_(0) {}

// Move the tank one unit forward
void Tank::move() {
    position_++;
}

// Fire a projectile from the tank's current position
Projectile* Tank::fire() {
    return new Projectile(position_);
}

// Get the current position of the tank
int Tank::get_position() const {
    return position_;
}