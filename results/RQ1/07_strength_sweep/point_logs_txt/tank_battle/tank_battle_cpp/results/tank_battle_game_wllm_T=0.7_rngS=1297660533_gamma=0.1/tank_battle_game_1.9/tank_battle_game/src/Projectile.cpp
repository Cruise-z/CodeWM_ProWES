#include "Projectile.h"

// Default constructor - creates projectile at origin with zero velocity
Projectile::Projectile() 
    : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {}

// Constructor with initial position and velocity
Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

// Move the projectile based on its velocity
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

// Check for collision with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    // Calculate the distance between the two projectiles
    float dx = x_ - other.x_;
    float dy = y_ - other.y_;
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with the square of the collision radius to avoid sqrt calculation
    float collision_radius_squared = kCollisionRadius_ * kCollisionRadius_;
    
    return distance_squared <= collision_radius_squared;
}

// Get the current x-coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}