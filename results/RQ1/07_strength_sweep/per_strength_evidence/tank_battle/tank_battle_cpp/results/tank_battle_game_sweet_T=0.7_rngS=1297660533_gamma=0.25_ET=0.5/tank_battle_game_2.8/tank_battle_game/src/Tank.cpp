#include "Tank.h"

/**
 * @brief Constructs a new Tank object at the origin.
 */
Tank::Tank() : x_(0.0f), y_(0.0f) {}

/**
 * @brief Constructs a new Tank object at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank in the specified direction.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank's current position.
 * 
 * @return A new Projectile object fired from the tank
 */
Projectile Tank::fire() const {
    return Projectile(x_, y_, 1.0f, 1.0f);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate of the tank
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate of the tank
 */
float Tank::get_y() const {
    return y_;
}