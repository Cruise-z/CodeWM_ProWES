#include "Tank.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @return True if projectile was fired successfully, false otherwise
 */
bool Tank::fire() {
    // In a simplified implementation, we always succeed in firing
    // A more complex implementation might consider ammo, cooldown, etc.
    return true;
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return Current x coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return Current y coordinate
 */
int Tank::get_y() const {
    return y_;
}