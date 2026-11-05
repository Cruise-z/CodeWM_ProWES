#include "Tank.h"
#include "Projectile.h"

// Default constructor - creates a tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), direction_(0.0f), speed_(1.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), direction_(0.0f), speed_(1.0f) {}

// Move the tank one unit in the current direction
void Tank::move() {
    x_ += speed_ * cos(direction_);
    y_ += speed_ * sin(direction_);
}

// Fire a projectile from the tank
Projectile Tank::fire() {
    // Create a projectile at the tank's current position with the same direction and speed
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