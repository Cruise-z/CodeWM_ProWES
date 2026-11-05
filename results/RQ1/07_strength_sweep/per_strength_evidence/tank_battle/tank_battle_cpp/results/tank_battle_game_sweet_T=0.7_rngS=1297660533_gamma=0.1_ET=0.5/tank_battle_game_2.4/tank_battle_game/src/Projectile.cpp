#include "Projectile.h"

// Default constructor - initializes projectile at origin with zero velocity
Projectile::Projectile() : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {}

// Constructor with specified position and velocity
Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

// Move the projectile based on its current velocity
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

// Check for collision with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection: check if positions are equal
    return (x_ == other.x_ && y_ == other.y_);
}

// Get the current x-coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}