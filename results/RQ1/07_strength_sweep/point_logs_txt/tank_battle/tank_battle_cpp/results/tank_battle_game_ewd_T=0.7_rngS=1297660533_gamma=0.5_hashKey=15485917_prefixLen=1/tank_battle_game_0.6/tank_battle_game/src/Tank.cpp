#include "Tank.h"
#include <iostream>

/**
 * @brief Construct a new Tank object
 * 
 * Initializes the tank at a default position.
 */
Tank::Tank() : x_(0.0f), y_(0.0f), cooldown_(0) {
}

/**
 * @brief Destroy the Tank object
 * 
 * Cleans up any resources held by the tank.
 */
Tank::~Tank() {
}

/**
 * @brief Move the tank
 * 
 * Updates the tank's position based on its movement logic.
 */
void Tank::move() {
    // Simple movement logic - move right
    x_ += kMovementSpeed;
    
    // Reduce cooldown if it's above zero
    if (cooldown_ > 0) {
        cooldown_--;
    }
}

/**
 * @brief Fire a projectile
 * 
 * Creates and launches a projectile from the tank's position.
 * 
 * @return true if projectile was fired successfully
 * @return false if unable to fire (e.g., cooldown period)
 */
bool Tank::fire() {
    // Check if tank is ready to fire
    if (cooldown_ <= 0) {
        // In a real implementation, this would create a projectile
        // For now, we just reset the cooldown
        cooldown_ = kMaxCooldown;
        return true;
    }
    
    return false;
}

/**
 * @brief Get the tank's current x position
 * 
 * @return float The x coordinate of the tank's position
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the tank's current y position
 * 
 * @return float The y coordinate of the tank's position
 */
float Tank::get_y() const {
    return y_;
}