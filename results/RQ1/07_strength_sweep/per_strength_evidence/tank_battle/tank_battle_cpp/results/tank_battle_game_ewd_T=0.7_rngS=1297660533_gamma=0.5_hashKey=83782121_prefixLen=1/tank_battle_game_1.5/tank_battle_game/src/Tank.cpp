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
    // Simple movement logic - move right by 1 unit
    x_ += 1.0f;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's current position.
 */
void Tank::fire() {
    // In a more complex implementation, this might create a projectile
    // and set its initial position to the tank's current position
    // For now, we'll just have this method exist without doing anything
    // since projectile creation is handled by the GameEngine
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