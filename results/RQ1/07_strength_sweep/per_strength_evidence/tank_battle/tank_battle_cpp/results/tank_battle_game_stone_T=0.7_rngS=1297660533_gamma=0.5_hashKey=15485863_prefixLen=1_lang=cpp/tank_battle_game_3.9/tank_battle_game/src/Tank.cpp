#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank by a specified amount
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank's current position
 * 
 * @return A pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's current position with no initial velocity
    return new Projectile(x_, y_, 0, 0);
}

/**
 * @brief Gets the current x-coordinate of the tank
 * 
 * @return Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank
 * 
 * @return Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}