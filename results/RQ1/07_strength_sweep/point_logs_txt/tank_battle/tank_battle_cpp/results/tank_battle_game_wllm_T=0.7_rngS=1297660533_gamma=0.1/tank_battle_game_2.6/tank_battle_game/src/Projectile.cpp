#include "Projectile.h"

// Default constructor - creates projectile at position (0, 0) with zero velocity
Projectile::Projectile() 
    : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f) {}

// Constructor with initial position and velocity
Projectile::Projectile(float x, float y, float vx, float vy) 
    : x_(x), y_(y), vx_(vx), vy_(vy) {}

// Move the projectile according to its velocity
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

// Check for collision with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection based on position comparison
    // Two projectiles collide if they occupy the same position
    return (x_ == other.x_) && (y_ == other.y_);
}

// Get the current x-coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}