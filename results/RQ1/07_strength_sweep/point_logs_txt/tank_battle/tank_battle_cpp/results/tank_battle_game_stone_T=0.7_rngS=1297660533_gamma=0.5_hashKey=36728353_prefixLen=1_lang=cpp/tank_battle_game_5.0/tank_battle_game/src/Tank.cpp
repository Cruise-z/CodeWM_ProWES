#include "Tank.h"

/**
 * @brief Construct a new Tank object at the specified position
 * 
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
 * 
 * This method updates the tank's position based on its movement logic.
 */
void Tank::move() {
    // For simplicity, move the tank one unit to the right
    x_++;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Projectile The newly created projectile
 */
Tank::Projectile Tank::fire() {
    // Create a projectile at the tank's current position with velocity (1, 1)
    return Projectile(x_, y_, 1, 1);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return int The x coordinate
 */
int Tank::x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return int The y coordinate
 */
int Tank::y() const {
    return y_;
}