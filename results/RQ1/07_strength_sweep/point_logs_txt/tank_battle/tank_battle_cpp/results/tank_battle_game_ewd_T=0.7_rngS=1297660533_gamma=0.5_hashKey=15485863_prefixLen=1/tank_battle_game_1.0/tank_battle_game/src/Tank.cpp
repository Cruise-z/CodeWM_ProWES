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
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    projectile->setPosition(x_, y_);
    return projectile;
}

/**
 * @brief Get the current x position of the tank
 * 
 * @return int X coordinate
 */
int Tank::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the tank
 * 
 * @return int Y coordinate
 */
int Tank::getY() const {
    return y_;
}

/**
 * @brief Set the position of the tank
 * 
 * @param x X coordinate
 * @param y Y coordinate
 */
void Tank::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}