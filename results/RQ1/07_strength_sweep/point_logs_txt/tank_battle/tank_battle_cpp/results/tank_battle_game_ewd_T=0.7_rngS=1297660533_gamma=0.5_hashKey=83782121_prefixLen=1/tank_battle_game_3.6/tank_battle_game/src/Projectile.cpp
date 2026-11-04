#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile with default properties such as position and velocity.
 */
Projectile::Projectile() 
    : x_position_(0), 
      y_position_(0), 
      x_velocity_(0), 
      y_velocity_(0), 
      active_(false) {}

/**
 * @brief Moves the projectile based on its current velocity.
 * 
 * Updates the projectile's position according to its velocity vector.
 */
void Projectile::move() {
    if (active_) {
        x_position_ += x_velocity_;
        y_position_ += y_velocity_;
    }
}

/**
 * @brief Checks for collision with other game objects.
 * 
 * Determines whether the projectile has collided with another object,
 * such as a tank or an obstacle.
 * 
 * @return true if a collision has occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // For this minimal implementation, we'll consider a collision
    // if the projectile is active and has moved beyond a certain distance
    // In a more complete implementation, this would check against other game objects
    return active_ && (x_position_ > 100 || y_position_ > 100);
}