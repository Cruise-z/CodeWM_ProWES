#include "Tank.h"

// Constructor with default position and direction
Tank::Tank(int x, int y, int direction) 
    : x_(x), y_(y), direction_(direction) {}

// Move the tank forward
void Tank::move() {
    // For simplicity, we'll just move the tank forward in its current direction
    // In a real implementation, this might involve trigonometric calculations
    // to move in the direction specified by direction_
    x_ += 1;  // Move 1 unit to the right
    y_ += 1;  // Move 1 unit up
}

// Fire a projectile from the tank
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's current position
    // with the same direction as the tank
    return std::make_unique<Projectile>(x_, y_, direction_);
}

// Get tank position
int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}

// Get tank direction
int Tank::get_direction() const {
    return direction_;
}