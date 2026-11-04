#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_position_(0),
      y_position_(0),
      velocity_x_(0),
      velocity_y_(5),  // Move upward by default
      active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic.
 */
void Projectile::move() {
    if (!active_) return;
    
    // Update position based on velocity
    x_position_ += velocity_x_;
    y_position_ += velocity_y_;
}

/**
 * @brief Check for collision with other objects
 * 
 * This method determines if the projectile has collided with something.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision detection - consider collision if projectile goes off-screen
    // In a real implementation, this would check against other game objects
    if (y_position_ < 0 || y_position_ > 1000) {  // Assuming screen height is 1000
        active_ = false;
        return true;
    }
    
    // For this exercise, we'll consider collision with ground as well
    if (y_position_ > 800) {  // Assuming ground level at 800
        active_ = false;
        return true;
    }
    
    return false;
}