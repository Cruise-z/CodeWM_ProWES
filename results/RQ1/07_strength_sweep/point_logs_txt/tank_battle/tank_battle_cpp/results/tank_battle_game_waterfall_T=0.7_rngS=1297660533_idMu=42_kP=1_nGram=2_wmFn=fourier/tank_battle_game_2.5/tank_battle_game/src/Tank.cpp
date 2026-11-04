#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate of the tank
 * @param y Initial y coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Move the tank in a specified direction
 * 
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(x_, y_);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return int Current x coordinate
 */
int Tank::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return int Current y coordinate
 */
int Tank::getY() const {
    return y_;
}