#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 * 
 * Initializes the projectile with default position and state.
 */
Projectile::Projectile() : x_(0), y_(0), speed_(10), collided_(false) {}

/**
 * @brief Moves the projectile forward
 * 
 * Updates the projectile's position based on its current direction
 * and speed.
 */
void Projectile::move() {
    // For simplicity, we're moving the projectile forward in the x-direction
    x_ += speed_;
}

/**
 * @brief Checks if the projectile has collided
 * 
 * Determines whether the projectile has collided with an obstacle
 * or target. Initially returns false as no collision has occurred.
 * 
 * @return true if collision has occurred
 * @return false if no collision has occurred
 */
bool Projectile::check_collision() {
    // For demonstration purposes, let's say collision occurs after moving a certain distance
    // In a real game, this would check against obstacles or targets
    if (x_ > 100) {  // Simple collision condition
        collided_ = true;
    }
    return collided_;
}