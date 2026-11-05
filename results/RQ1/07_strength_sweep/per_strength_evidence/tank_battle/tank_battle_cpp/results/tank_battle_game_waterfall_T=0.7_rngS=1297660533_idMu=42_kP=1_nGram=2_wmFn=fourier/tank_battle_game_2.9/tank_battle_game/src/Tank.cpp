#include "Tank.h"
#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(float x, float y)
    : x_(x), y_(y) {}

/**
 * @brief Move the tank by a given offset
 * 
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(x_, y_);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return float X coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return float Y coordinate
 */
float Tank::get_y() const {
    return y_;
}