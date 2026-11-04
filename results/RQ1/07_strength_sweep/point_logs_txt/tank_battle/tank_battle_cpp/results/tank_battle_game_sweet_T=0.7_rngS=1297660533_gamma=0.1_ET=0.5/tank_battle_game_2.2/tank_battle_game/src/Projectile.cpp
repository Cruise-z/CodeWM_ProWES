#include "Projectile.h"

Projectile::Projectile() 
    : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {
    // Default constructor initializes projectile at origin with zero velocity
}

Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {
    // Constructor with initial position and velocity
}

void Projectile::move() {
    // Update position based on velocity
    x_ += vel_x_;
    y_ += vel_y_;
}

bool Projectile::check_collision(const Projectile& other) const {
    // Two projectiles collide if they occupy the same position
    return (x_ == other.x_) && (y_ == other.y_);
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}