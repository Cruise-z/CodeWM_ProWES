#include "Tank.h"

/**
 * @brief Constructs a new Tank instance.
 * 
 * Initializes the tank at position (0, 0) with no velocity.
 */
Tank::Tank() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

/**
 * @brief Moves the tank based on its current velocity.
 * 
 * Updates the tank's position by adding its velocity components
 * to its current coordinates.
 */
void Tank::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile with initial velocity
 * based on the tank's orientation and position.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    // For simplicity, we'll fire the projectile in the positive x direction
    // with the same speed as the tank's current velocity
    return new Projectile(x_, y_, dx_, dy_);
}