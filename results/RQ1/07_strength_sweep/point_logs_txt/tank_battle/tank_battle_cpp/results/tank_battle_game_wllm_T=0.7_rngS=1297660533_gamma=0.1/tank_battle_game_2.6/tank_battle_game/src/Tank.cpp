#include "Tank.h"
#include "Projectile.h"

// Default constructor - creates tank at position (0, 0)
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(1.0f), direction_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), speed_(1.0f), direction_(0.0f) {}

// Move the tank one unit in the current direction
void Tank::move() {
    x_ += speed_ * cos(direction_);
    y_ += speed_ * sin(direction_);
}

// Fire a projectile from the tank
Projectile Tank::fire() {
    // Create projectile at tank's current position with velocity in tank's direction
    return Projectile(x_, y_, speed_ * cos(direction_), speed_ * sin(direction_));
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}