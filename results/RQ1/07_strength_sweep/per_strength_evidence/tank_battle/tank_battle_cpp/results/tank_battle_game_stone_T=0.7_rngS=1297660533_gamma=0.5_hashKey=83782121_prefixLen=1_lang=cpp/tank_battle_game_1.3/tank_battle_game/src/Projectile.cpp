#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 */
Projectile::Projectile()
    : x_(0),
      y_(0),
      active_(true) {}

/**
 * @brief Moves the projectile
 */
void Projectile::move() {
    // Simple movement logic - increment x position
    x_++;
}

/**
 * @brief Checks if the projectile has collided
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision logic - consider collision if projectile moves beyond a certain distance
    // In a real implementation, this would involve more complex collision detection
    return x_ > 100;  // Example condition for collision
}