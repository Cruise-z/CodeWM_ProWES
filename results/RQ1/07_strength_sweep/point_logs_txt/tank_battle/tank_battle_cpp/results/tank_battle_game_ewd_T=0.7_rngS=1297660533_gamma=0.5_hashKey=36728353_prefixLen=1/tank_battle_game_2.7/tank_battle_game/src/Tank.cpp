#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(5.0f), direction_(0.0f) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * Updates the tank's position based on its current direction and speed.
 */
void Tank::move() {
    // Simple movement logic - in a real game this would be more complex
    // For now, we'll just update position based on direction and speed
    x_ += speed_ * cos(direction_ * M_PI / 180.0);
    y_ += speed_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Fire a projectile
 * 
 * Creates and launches a projectile from the tank's position.
 * 
 * @return true if projectile was successfully fired, false otherwise
 */
bool Tank::fire() {
    // In a real implementation, this would create a projectile at the tank's position
    // For now, we just return true to indicate successful firing
    return true;
}

/**
 * @brief Get the tank's x coordinate
 * 
 * @return float the x coordinate of the tank's position
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the tank's y coordinate
 * 
 * @return float the y coordinate of the tank's position
 */
float Tank::get_y() const {
    return y_;
}