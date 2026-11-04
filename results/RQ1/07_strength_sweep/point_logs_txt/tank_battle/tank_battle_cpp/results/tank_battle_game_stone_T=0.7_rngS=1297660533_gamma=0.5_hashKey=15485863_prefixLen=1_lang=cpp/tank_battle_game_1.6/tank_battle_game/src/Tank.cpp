#include "Tank.h"

/**
 * @brief Constructs a new Tank object
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Moves the tank to a new position
 * 
 * @param x The x coordinate to move to
 * @param y The y coordinate to move to
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * @return A new Projectile object representing the fired projectile
 */
Projectile Tank::fire() {
    // Create a projectile at the tank's current position
    Projectile projectile;
    projectile.move(x_, y_);
    return projectile;
}