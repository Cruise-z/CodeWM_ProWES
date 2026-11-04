#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() 
    : x_position_(0), 
      y_position_(0), 
      x_velocity_(5), 
      y_velocity_(0), 
      active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    if (active_) {
        x_position_ += x_velocity_;
        y_position_ += y_velocity_;
    }
}

/**
 * @brief Check for collisions with other entities
 * 
 * Determines if the projectile has collided with any other game entities.
 * 
 * @return true if a collision occurred
 * @return false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision logic - consider collision if projectile moves off screen
    // In a real implementation, this would check against other entities
    if (x_position_ > 1000 || x_position_ < 0) {
        active_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Get the projectile's x position
 * 
 * @return int x coordinate of the projectile's position
 */
int Projectile::get_x_position() const {
    return x_position_;
}

/**
 * @brief Get the projectile's y position
 * 
 * @return int y coordinate of the projectile's position
 */
int Projectile::get_y_position() const {
    return y_position_;
}