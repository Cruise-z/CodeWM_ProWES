#include "Tank.h"
#include "Projectile.h"

// Default constructor - creates tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), angle_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), angle_(0.0f) {}

// Move the tank forward based on its current orientation
void Tank::move() {
    // Simple movement: move forward in the direction the tank is facing
    // For simplicity, we'll assume movement along the x-axis
    x_ += 1.0f;  // Move 1 unit forward
}

// Fire a projectile from the tank
Projectile Tank::fire() {
    // Create a projectile at the tank's position with some initial velocity
    // In a real implementation, this would depend on tank's orientation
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