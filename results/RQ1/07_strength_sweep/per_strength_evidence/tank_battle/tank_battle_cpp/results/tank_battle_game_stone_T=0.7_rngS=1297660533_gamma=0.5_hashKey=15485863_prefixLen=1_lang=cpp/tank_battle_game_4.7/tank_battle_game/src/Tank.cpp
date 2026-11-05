#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object at the specified position
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), 
      y_(y) {
}

/**
 * @brief Moves the tank by a specified amount
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * @return A pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's position with no initial velocity
    // In a real implementation, this might have different behavior
    return new Projectile(x_, y_, 0, 0);
}

/**
 * @brief Gets the current x-coordinate of the tank
 * 
 * @return The x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank
 * 
 * @return The y-coordinate
 */
int Tank::get_y() const {
    return y_;
}