#include "Tank.h"

// Default constructor - initializes tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), vx_(0.0f), vy_(0.0f) {}

// Move the tank according to its velocity
void Tank::move() {
    x_ += vx_;
    y_ += vy_;
}

// Fire a projectile from the tank
Projectile Tank::fire() {
    // Create a projectile at the tank's current position with a fixed velocity
    // For simplicity, we'll use a predefined velocity (1.0, 0.0) for demonstration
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