#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_(0.0f), y_(0.0f) {
}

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
    // For simplicity, we'll just increment the x position
    // In a real implementation, this would involve more complex physics
    x_ += 1.0f;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's current position.
 */
void Tank::fire() {
    // In a real implementation, this would create a projectile
    // For now, we'll just print a message to indicate firing
    // The actual projectile creation would happen in the GameEngine
}

/**
 * @brief Set the tank's position
 * 
 * @param x X coordinate of the tank's position
 * @param y Y coordinate of the tank's position
 */
void Tank::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the tank's position
 * 
 * @param x Reference to store the X coordinate
 * @param y Reference to store the Y coordinate
 */
void Tank::getPosition(float& x, float& y) const {
    x = x_;
    y = y_;
}