#include "Tank.h"
#include "Projectile.h"

// Constructor implementation
Tank::Tank() : position_(0) {}

// Destructor implementation
Tank::~Tank() = default;

// Move the tank by incrementing its position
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