#include "Projectile.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile object
 * 
 * Initializes the projectile with default properties such as position,
 * direction, and velocity. The projectile is initially inactive.
 */
Projectile::Projectile() 
    : x_position_(0),
      y_position_(0),
      direction_(0),
      speed_(10),
      active_(false) {
}

/**
 * @brief Moves the projectile forward
 * 
 * Updates the projectile's position based on its current direction
 * and speed. This method should be called regularly during the game
 * loop to simulate continuous movement.
 */
void Projectile::move() {
    if (!active_) {
        return;
    }
    
    // Update position based on direction and speed
    x_position_ += speed_ * cos(direction_ * M_PI / 180.0);
    y_position_ += speed_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Checks if the projectile has collided with something
 * 
 * Determines whether the projectile has collided with an obstacle
 * or target. Returns true if a collision has occurred, false otherwise.
 * 
 * @return bool True if collision detected, false otherwise
 */
bool Projectile::check_collision() {
    // For simplicity, we'll consider a collision if the projectile
    // moves beyond a certain distance (e.g., 100 units)
    // In a real implementation, this would check against obstacles or targets
    const int max_distance = 100;
    const int distance_squared = x_position_ * x_position_ + y_position_ * y_position_;
    
    return distance_squared > max_distance * max_distance;
}