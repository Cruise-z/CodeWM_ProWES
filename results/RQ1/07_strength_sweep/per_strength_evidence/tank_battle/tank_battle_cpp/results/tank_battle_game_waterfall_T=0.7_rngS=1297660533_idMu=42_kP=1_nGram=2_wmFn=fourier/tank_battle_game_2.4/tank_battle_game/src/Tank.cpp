#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_(0.0f),
      y_(0.0f),
      direction_(0.0f),
      speed_(1.0f) {
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank in the current direction
 * 
 * This method updates the tank's position based on its velocity and direction.
 */
void Tank::move() {
    // Simple movement logic - update position based on direction and speed
    // In a real implementation, this might involve trigonometric calculations
    // for precise movement along the direction vector
    
    // For now, we'll just increment the x position based on direction
    // This is a simplified version for demonstration purposes
    x_ += speed_ * 0.1f; // Move 0.1 units per move call
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile in the tank's current direction.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // with the same direction and speed as the tank
    return new Projectile(x_, y_, direction_, speed_);
}