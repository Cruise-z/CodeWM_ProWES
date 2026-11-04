#include "Tank.h"

/**
 * @brief Constructs a new Tank object
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Moves the tank to a new position
 * 
 * @param x The x-coordinate of the new position
 * @param y The y-coordinate of the new position
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * @return A Projectile object representing the fired projectile
 */
Tank::Projectile Tank::fire() {
    // Create a projectile at the tank's current position
    Projectile projectile;
    projectile.move(x_, y_);
    return projectile;
}