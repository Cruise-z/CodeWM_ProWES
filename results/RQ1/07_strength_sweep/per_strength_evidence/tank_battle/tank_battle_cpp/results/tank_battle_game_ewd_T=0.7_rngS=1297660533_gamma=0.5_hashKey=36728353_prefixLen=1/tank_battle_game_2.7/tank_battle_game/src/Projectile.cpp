#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() 
    : x_(0.0f), y_(0.0f), velocity_(10.0f), direction_(0.0f), active_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * Updates the projectile's position based on its velocity and direction.
 */
void Projectile::move() {
    if (!active_) {
        return;
    }
    
    // Update position based on velocity and direction
    x_ += velocity_ * cos(direction_ * M_PI / 180.0);
    y_ += velocity_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Check for collisions with other entities
 * 
 * Determines if the projectile has collided with any other game entities.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For simplicity, we'll consider a collision if the projectile moves beyond 
    // a certain distance from the origin (simulating hitting a boundary)
    // In a real game, this would check against other entities like tanks
    const float max_distance = 1000.0f;
    const float distance = sqrt(x_ * x_ + y_ * y_);
    
    if (distance > max_distance) {
        active_ = false;
        return true; // Collision detected
    }
    
    return false; // No collision
}

/**
 * @brief Get the projectile's x coordinate
 * 
 * @return float the x coordinate of the projectile's position
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's y coordinate
 * 
 * @return float the y coordinate of the projectile's position
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Get the projectile's velocity
 * 
 * @return float the velocity of the projectile
 */
float Projectile::get_velocity() const {
    return velocity_;
}