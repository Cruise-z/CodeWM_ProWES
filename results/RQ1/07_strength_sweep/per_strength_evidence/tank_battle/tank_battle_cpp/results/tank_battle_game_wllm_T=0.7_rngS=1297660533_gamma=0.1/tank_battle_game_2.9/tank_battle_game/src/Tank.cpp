#include "Tank.h"

// Default constructor
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(1.0f), direction_(0.0f) {}

// Constructor with initial position
Tank::Tank(float x, float y) : x_(x), y_(y), speed_(1.0f), direction_(0.0f) {}

// Move the tank in the current direction
void Tank::move() {
    x_ += speed_ * cos(direction_);
    y_ += speed_ * sin(direction_);
}

// Fire a projectile from the tank
Projectile* Tank::fire() {
    // Create a projectile at the tank's position with the tank's direction
    // For simplicity, we'll assume a fixed projectile speed
    float projectile_speed = 2.0f;
    float vx = projectile_speed * cos(direction_);
    float vy = projectile_speed * sin(direction_);
    
    // Create and return a new projectile
    // Note: In a real implementation, this might use a factory or pool
    return new Projectile(x_, y_, vx, vy);
}

// Get the current x-coordinate of the tank
float Tank::get_x() const {
    return x_;
}

// Get the current y-coordinate of the tank
float Tank::get_y() const {
    return y_;
}