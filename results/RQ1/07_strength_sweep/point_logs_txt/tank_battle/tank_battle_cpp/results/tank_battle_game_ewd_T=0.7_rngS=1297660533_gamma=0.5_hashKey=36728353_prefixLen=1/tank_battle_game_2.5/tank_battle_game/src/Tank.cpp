#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : x_position_(0), y_position_(0), is_firing_(false) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method updates the tank's position based on its movement logic.
 */
void Tank::move() {
    // Simple movement logic - increment y position
    y_position_++;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's position.
 * 
 * @return true if projectile was successfully fired, false otherwise
 */
bool Tank::fire() {
    // For simplicity, always allow firing
    is_firing_ = true;
    return true;
}