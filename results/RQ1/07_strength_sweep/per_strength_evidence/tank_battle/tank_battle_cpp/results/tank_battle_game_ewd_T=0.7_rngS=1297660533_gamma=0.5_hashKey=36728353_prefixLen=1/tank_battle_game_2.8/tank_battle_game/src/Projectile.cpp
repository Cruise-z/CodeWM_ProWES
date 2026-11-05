#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() 
    : x_(0), 
      y_(0), 
      velocity_x_(5), 
      velocity_y_(0), 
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
        x_ += velocity_x_;
        y_ += velocity_y_;
    }
}

/**
 * @brief Check for collision with other entities
 * 
 * This method determines if the projectile has collided with any other
 * game entities such as tanks or obstacles.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision detection - in a real game this would be more complex
    // For now, we'll consider a collision if the projectile goes off-screen
    if (x_ < 0 || x_ > 1000 || y_ < 0 || y_ > 1000) {
        active_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Get the projectile's current x coordinate
 * 
 * @return int The x coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's current y coordinate
 * 
 * @return int The y coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}