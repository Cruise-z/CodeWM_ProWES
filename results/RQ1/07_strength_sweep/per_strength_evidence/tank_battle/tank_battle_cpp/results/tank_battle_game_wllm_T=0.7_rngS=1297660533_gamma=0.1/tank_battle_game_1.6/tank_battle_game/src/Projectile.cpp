#include "Projectile.h"
#include <cmath>

// Constructor implementation
Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile based on its velocity
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

// Check if this projectile collides with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    // Calculate the distance between the two projectiles
    float dx = x_ - other.x_;
    float dy = y_ - other.y_;
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with the sum of their radii squared
    float radius_sum = kCollisionRadius_ + kCollisionRadius_;
    return distance_squared <= (radius_sum * radius_sum);
}

// Get the current x-coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}