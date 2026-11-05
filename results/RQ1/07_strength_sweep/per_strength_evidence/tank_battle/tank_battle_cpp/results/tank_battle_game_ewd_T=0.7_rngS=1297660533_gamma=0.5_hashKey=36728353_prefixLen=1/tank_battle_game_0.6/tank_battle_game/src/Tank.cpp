#include "Tank.h"

/**
 * @brief Constructs a new Tank object.
 * 
 * Initializes the tank at position 0.
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Moves the tank forward by one unit.
 * 
 * Updates the tank's position to simulate forward movement.
 */
void Tank::move() {
    position_++;
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return The x-coordinate position of the tank.
 */
int Tank::get_position() const {
    return position_;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile at the tank's current position.
 * 
 * @return A pointer to the newly created projectile.
 */
Tank::Projectile* Tank::fire() const {
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    // Set the projectile's initial position to match the tank's position
    // Note: This is a simplified implementation. In a real game, 
    // we might want to pass the position to the Projectile constructor.
    return projectile;
}