#include "Tank.h"
#include "Projectile.h"
#include <cmath>

// Default constructor - creates tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(1.0f), direction_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), speed_(1.0f), direction_(0.0f) {}

// Move the tank in the current direction
void Tank::move() {
    x_ += speed_ * cosf(direction_);
    y_ += speed_ * sinf(direction_);
}

// Fire a projectile from the tank
Projectile* Tank::fire() {
    // Create projectile at tank's current position with same direction as tank
    return new Projectile(x_, y_, speed_ * cosf(direction_), speed_ * sinf(direction_));
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}

// Set the position of the tank
void Tank::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}