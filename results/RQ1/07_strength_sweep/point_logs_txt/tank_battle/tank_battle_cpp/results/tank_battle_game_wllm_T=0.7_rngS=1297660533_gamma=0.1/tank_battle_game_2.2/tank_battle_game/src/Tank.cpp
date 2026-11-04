#include "Tank.h"

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @param direction_x X-component of the projectile's direction
 * @param direction_y Y-component of the projectile's direction
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(float direction_x, float direction_y) {
    // Create a new projectile at the tank's current position with the specified direction
    return new Projectile(x_, y_, direction_x, direction_y);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return float The x-coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return float The y-coordinate
 */
float Tank::get_y() const {
    return y_;
}