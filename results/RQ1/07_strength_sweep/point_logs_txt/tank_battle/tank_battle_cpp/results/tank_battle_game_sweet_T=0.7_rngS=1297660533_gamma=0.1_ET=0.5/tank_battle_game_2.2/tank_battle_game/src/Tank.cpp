#include "Tank.h"

Tank::Tank() : x_(0.0f), y_(0.0f), angle_(0.0f) {
    // Default constructor initializes tank at origin with no rotation
}

Tank::Tank(float x, float y) : x_(x), y_(y), angle_(0.0f) {
    // Constructor with initial position
}

void Tank::move() {
    // Simplified movement: move one unit forward in current direction
    // For simplicity, assume movement is along the x-axis (angle = 0)
    x_ += 1.0f;
}

Projectile Tank::fire() const {
    // Create a projectile at the tank's position with velocity in the tank's direction
    // For simplicity, assume the projectile moves in the same direction as the tank
    return Projectile(x_, y_, 1.0f, 0.0f);
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}