#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_(0), y_(0) {
}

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
    // For now, we'll return a simple projectile at the tank's position
    Projectile* projectile = new Projectile();
    projectile->setPosition(x_, y_);
    return projectile;
}

/**
 * @brief Get the current x position of the tank
 * @return The x position
 */
int Tank::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the tank
 * @return The y position
 */
int Tank::getY() const {
    return y_;
}

/**
 * @brief Set the position of the tank
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Tank::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}