#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object at the specified position.
 * 
 * @param x The initial x-coordinate of the tank.
 * @param y The initial y-coordinate of the tank.
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank by the specified delta values.
 * 
 * @param dx The change in x-coordinate.
 * @param dy The change in y-coordinate.
 */
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank's position.
 * 
 * @return A new Projectile object fired from this tank.
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's position, moving right
    return new Projectile(x_, y_, 1.0f, 0.0f);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate.
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate.
 */
float Tank::get_y() const {
    return y_;
}