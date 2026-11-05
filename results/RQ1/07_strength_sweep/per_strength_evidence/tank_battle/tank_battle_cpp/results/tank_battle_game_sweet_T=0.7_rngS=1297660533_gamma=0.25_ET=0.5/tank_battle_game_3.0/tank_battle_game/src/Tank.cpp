#include "Tank.h"

// Default constructor - creates a tank at the origin (0, 0)
Tank::Tank() : x_(0.0f), y_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y) {}

// Move the tank by specified deltas
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

// Fire a projectile from the tank's current position
Projectile Tank::fire() {
    // Create a projectile at the tank's current position with some default velocity
    return Projectile(x_, y_, 1.0f, 0.0f);
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}