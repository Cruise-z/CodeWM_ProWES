#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() {
    // Initialize tank properties if needed
    // For now, keeping it simple as per the design
}

/**
 * @brief Move the tank in the game world
 * 
 * This method updates the tank's position based on game rules.
 */
void Tank::move() {
    // Implementation for tank movement logic
    // For now, keeping it simple as per the design
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Projectile* Pointer to the newly fired projectile
 */
Projectile* Tank::fire() {
    // Create and return a new projectile
    return new Projectile();
}