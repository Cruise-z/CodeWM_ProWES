#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank by one unit in its current direction.
 * 
 * This method updates the tank's position based on its current direction.
 * For simplicity, this implementation assumes movement in the positive x direction.
 */
void Tank::move() {
    x_ += 1.0f;  // Move one unit to the right
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile object that starts at the tank's
 * position and moves in the tank's current direction.
 * 
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create projectile at tank's position, moving in positive x direction
    return new Projectile(x_, y_, 1.0f, 0.0f);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return Current x-coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return Current y-coordinate
 */
float Tank::get_y() const {
    return y_;
}