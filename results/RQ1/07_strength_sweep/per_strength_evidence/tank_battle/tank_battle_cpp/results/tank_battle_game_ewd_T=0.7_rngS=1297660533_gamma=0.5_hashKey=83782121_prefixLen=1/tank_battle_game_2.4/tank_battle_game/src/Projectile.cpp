#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile with default properties such as position
 * and velocity. The projectile starts in a deactivated state.
 */
Projectile::Projectile()
    : x_(0.0),
      y_(0.0),
      vx_(0.0),
      vy_(0.0),
      active_(false) {
    // Initialize projectile properties with default values
    // The projectile starts deactivated and at origin position
}

/**
 * @brief Moves the projectile according to its current velocity.
 * 
 * Updates the projectile's position based on its velocity vector.
 * This method should be called regularly during the game loop to
 * simulate continuous movement.
 */
void Projectile::move() {
    if (active_) {
        // Update position based on velocity
        x_ += vx_;
        y_ += vy_;
    }
}

/**
 * @brief Checks if the projectile has collided with any game object.
 * 
 * Determines whether the projectile's current position intersects
 * with any other game object such as a tank or obstacle.
 * 
 * @return true if a collision has occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // For simplicity in this minimal implementation,
    // we'll consider a collision if the projectile is active
    // and has moved beyond a certain distance from origin
    // In a more complex implementation, this would check against
    // specific game objects like tanks or obstacles
    
    // Example collision condition: if projectile has moved 10 units from origin
    double distance_from_origin = sqrt(x_ * x_ + y_ * y_);
    return active_ && (distance_from_origin > 10.0);
}