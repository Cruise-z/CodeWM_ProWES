#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at position (0, 0).
 */
Tank::Tank() : x_(0.0f), y_(0.0f) {}

/**
 * @brief Construct a new Tank object at specified position.
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x coordinate of the tank
 * @return Current x coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * @return Current y coordinate
 */
float Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank's position
 * @return Pointer to the created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's current position, moving right
    return new Projectile(x_, y_, 1.0f, 0.0f);
}