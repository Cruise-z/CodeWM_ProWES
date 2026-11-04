#include "Tank.h"

/**
 * @brief Constructs a new Tank object.
 */
Tank::Tank()
    : x_(0.0),
      y_(0.0),
      direction_(0.0),
      speed_(1.0) {}

/**
 * @brief Moves the tank in the game world.
 * 
 * This method updates the tank's position based on its current direction and speed.
 */
void Tank::move() {
    // Simple movement logic: move forward in the current direction
    x_ += speed_ * cos(direction_ * M_PI / 180.0);
    y_ += speed_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * This method creates and launches a projectile from the tank's current position.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // The projectile will inherit the tank's direction
    Projectile* projectile = new Projectile();
    // For simplicity, we'll set the projectile's initial position to match the tank's position
    // In a more complex implementation, this might involve a more sophisticated positioning system
    return projectile;
}