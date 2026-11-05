#include "Tank.h"
#include "Projectile.h"

// Default constructor - creates tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), angle_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), angle_(0.0f) {}

// Move the tank forward based on its current orientation
void Tank::move() {
    // Simple movement: move forward in the direction the tank is facing
    // For simplicity, assume tank moves 1 unit forward each time
    x_ += cos(angle_);
    y_ += sin(angle_);
}

// Fire a projectile from the tank
Projectile Tank::fire() {
    // Create projectile at tank's position with velocity in tank's direction
    return Projectile(x_, y_, cos(angle_), sin(angle_));
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}