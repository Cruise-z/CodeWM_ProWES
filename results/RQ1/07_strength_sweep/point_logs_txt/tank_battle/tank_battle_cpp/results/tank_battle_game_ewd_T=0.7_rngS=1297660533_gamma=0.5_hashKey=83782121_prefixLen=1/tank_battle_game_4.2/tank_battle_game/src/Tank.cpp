#include "Tank.h"

/**
 * @brief Constructs a new Tank instance.
 */
Tank::Tank()
    : x_(0),
      y_(0),
      direction_(0) {}

/**
 * @brief Moves the tank forward.
 * 
 * This method updates the tank's position based on its current direction and speed.
 */
void Tank::move() {
    // For simplicity, we'll just move the tank forward by 1 unit in its current direction
    // In a real implementation, this would involve trigonometric calculations
    // and potentially more complex physics
    x_ += 1;  // Simple movement for demonstration
    y_ += 1;  // Simple movement for demonstration
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile at the tank's current position.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // Note: In a production environment, you might want to use smart pointers
    // or a factory pattern for memory management
    return new Projectile(x_, y_);
}

/**
 * @brief Gets the x-coordinate of the tank's position.
 * 
 * @return The x-coordinate of the tank's current position.
 */
int Tank::get_position_x() const {
    return x_;
}

/**
 * @brief Gets the y-coordinate of the tank's position.
 * 
 * @return The y-coordinate of the tank's current position.
 */
int Tank::get_position_y() const {
    return y_;
}