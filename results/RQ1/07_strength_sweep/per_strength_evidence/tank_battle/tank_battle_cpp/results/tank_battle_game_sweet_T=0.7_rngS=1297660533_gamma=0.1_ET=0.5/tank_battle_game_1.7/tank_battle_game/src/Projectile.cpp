#include "Projectile.h"

// Default constructor - creates projectile at origin (0, 0) with zero velocity
Projectile::Projectile() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

// Constructor with initial position and velocity
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

// Move the projectile according to its velocity
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

// Check if this projectile collides with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}

// Get the current x-coordinate
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate
float Projectile::get_y() const {
    return y_;
}