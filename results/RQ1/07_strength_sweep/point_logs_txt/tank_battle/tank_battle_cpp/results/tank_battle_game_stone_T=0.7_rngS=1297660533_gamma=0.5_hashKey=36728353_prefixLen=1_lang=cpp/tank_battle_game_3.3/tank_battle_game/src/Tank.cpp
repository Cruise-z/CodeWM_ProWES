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
 * @brief Move the tank to a new position
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank's current position
 * @return Projectile object fired from this tank
 */
Projectile Tank::fire() const {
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