#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_position_(0),
      y_position_(0),
      is_alive_(true) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method handles the tank's movement logic.
 */
void Tank::move() {
    // Simple movement logic - increment y position
    // In a real implementation, this would be more sophisticated
    y_position_++;
}

/**
 * @brief Fire a projectile
 * 
 * This method creates and launches a projectile from the tank.
 * 
 * @return true if projectile was fired successfully
 * @return false if firing failed
 */
bool Tank::fire() {
    // Simple firing logic - always successful for now
    // In a real implementation, this might depend on ammo, cooldown, etc.
    return is_alive_;
}