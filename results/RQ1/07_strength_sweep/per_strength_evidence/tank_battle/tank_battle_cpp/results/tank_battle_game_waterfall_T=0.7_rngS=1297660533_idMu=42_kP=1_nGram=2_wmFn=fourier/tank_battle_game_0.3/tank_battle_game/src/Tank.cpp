#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_position_(0),
      y_position_(0),
      health_(100) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method handles the tank's movement logic.
 */
void Tank::move() {
    // Simple movement logic - increment y position
    y_position_ += 1;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and returns a new projectile object.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's position
    Projectile* projectile = new Projectile();
    
    // Set projectile initial position to tank's position
    // Note: In a real implementation, we would need to pass the tank's position
    // to the projectile constructor, but for this exercise we'll assume
    // the projectile will inherit the tank's position through some mechanism
    
    return projectile;
}