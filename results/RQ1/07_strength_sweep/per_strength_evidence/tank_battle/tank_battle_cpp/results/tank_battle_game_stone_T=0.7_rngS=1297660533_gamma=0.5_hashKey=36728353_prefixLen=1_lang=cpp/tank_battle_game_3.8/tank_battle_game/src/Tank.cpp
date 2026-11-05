#include "Tank.h"

/**
 * @brief Construct a new Tank object at the specified position
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by one unit in the current direction
 */
void Tank::move() {
    // For simplicity, we'll move the tank diagonally by one unit
    x_++;
    y_++;
}

/**
 * @brief Fire a projectile from the tank's current position
 * @return Projectile object fired from this tank
 */
Projectile Tank::fire() {
    // Create a projectile at the tank's current position with a diagonal velocity
    return Projectile(x_, y_, 1, 1);
}

/**
 * @brief Get the current x coordinate of the tank
 * @return X coordinate
 */
int Tank::x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * @return Y coordinate
 */
int Tank::y() const {
    return y_;
}