#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * Initializes the projectile with default position, velocity, and state.
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) 
    : x_(x), 
      y_(y), 
      velocity_x_(5),  // Default horizontal velocity
      velocity_y_(0),  // Default vertical velocity
      active_(true) {} // Projectile starts as active

/**
 * @brief Destroy the Projectile object
 * 
 * Cleans up any resources held by the projectile.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile in the game world
 * 
 * Updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    if (active_) {
        x_ += velocity_x_;
        y_ += velocity_y_;
    }
}

/**
 * @brief Check for collisions with other game objects
 * 
 * Determines if the projectile has collided with any other entities.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // Simple collision detection logic
    // In a real implementation, this would check against other game objects
    // For this simplified version, we'll simulate a collision after moving a certain distance
    if (x_ > 100) {  // Simulate collision when reaching x=100
        active_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return int x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return int y coordinate
 */
int Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile is active
 * 
 * @return true if projectile is active, false otherwise
 */
bool Projectile::is_active() const {
    return active_;
}