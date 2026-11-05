#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank()
    : x_(0.0f),
      y_(0.0f) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return float The x coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return float The y coordinate
 */
float Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}