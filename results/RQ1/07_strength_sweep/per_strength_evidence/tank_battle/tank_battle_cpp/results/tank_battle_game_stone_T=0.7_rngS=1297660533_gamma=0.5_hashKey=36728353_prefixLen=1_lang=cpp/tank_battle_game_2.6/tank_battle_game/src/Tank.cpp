#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank
 * @return A pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // In a real implementation, this would create and return a new projectile
    // For this exercise, we'll just return nullptr to indicate no projectile created
    return nullptr;
}

/**
 * @brief Get the tank's current x position
 * @return The x coordinate
 */
int Tank::getX() const {
    return x_;
}

/**
 * @brief Get the tank's current y position
 * @return The y coordinate
 */
int Tank::getY() const {
    return y_;
}

/**
 * @brief Set the tank's position
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Tank::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}