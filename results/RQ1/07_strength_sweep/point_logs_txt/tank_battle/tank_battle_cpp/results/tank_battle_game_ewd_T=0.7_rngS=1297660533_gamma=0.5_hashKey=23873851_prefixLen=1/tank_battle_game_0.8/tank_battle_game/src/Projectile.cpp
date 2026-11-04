#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_(0.0f),
      y_(0.0f),
      direction_(0.0f),
      speed_(10.0f),
      active_(true) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity
 * 
 * This method updates the projectile's position based on its current velocity
 * and direction. It handles basic movement logic within the game world.
 */
void Projectile::move() {
    if (!active_) return;
    
    // Update position based on direction and speed
    x_ += speed_ * 0.1f * cos(direction_);
    y_ += speed_ * 0.1f * sin(direction_);
}

/**
 * @brief Check for collisions with other game objects
 * 
 * This method determines whether the projectile has collided with any
 * obstacles or targets in the game world. It handles collision detection
 * logic and can trigger appropriate responses.
 */
void Projectile::check_collision() {
    if (!active_) return;
    
    // Simple collision detection - mark as inactive if out of bounds
    // In a real implementation, this would check against other game objects
    if (x_ < 0 || x_ > 100 || y_ < 0 || y_ > 100) {
        active_ = false;
    }
}