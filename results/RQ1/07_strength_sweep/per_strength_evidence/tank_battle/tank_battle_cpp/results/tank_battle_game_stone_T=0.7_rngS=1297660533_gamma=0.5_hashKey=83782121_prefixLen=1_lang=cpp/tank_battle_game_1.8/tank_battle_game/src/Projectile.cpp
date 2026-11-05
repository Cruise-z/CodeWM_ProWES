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
    // Simple movement logic - increment y position (assuming upward movement)
    y_++;
}

/**
 * @brief Checks if the projectile has collided
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision logic - consider collision if projectile goes off-screen
    // For a more realistic game, this would check against tank positions or boundaries
    if (y_ > 100) {  // Assuming 100 is the screen height threshold
        active_ = false;
        return true;
    }
    return false;
}