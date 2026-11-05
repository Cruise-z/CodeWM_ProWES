#include "Tank.h"

// Default constructor - initializes tank at origin
Tank::Tank() : x_(0.0f), y_(0.0f), angle_(0.0f) {}

// Constructor with specified position
Tank::Tank(float x, float y) : x_(x), y_(y), angle_(0.0f) {}

// Move the tank forward based on its current angle
void Tank::move() {
    // Simple movement: move 1 unit forward in the direction the tank is facing
    const float speed = 1.0f;
    x_ += speed * cos(angle_);
    y_ += speed * sin(angle_);
}

// Fire a projectile from the tank's current position and direction
Projectile Tank::fire() {
    // Create projectile at tank's position with velocity in tank's direction
    const float speed = 2.0f;
    float vel_x = speed * cos(angle_);
    float vel_y = speed * sin(angle_);
    
    return Projectile(x_, y_, vel_x, vel_y);
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}