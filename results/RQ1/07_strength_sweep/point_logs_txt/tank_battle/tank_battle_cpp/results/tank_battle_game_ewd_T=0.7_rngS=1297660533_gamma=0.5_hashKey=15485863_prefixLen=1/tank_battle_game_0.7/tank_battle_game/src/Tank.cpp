#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_(0),  ///< Default x position
      y_(0) {  ///< Default y position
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
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    projectile->setPosition(x_, y_);
    return projectile;
}

/**
 * @brief Get the tank's current x position
 * @return The x position
 */
int Tank::getX() const {
    return x_;
}

/**
 * @brief Get the tank's current y position
 * @return The y position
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