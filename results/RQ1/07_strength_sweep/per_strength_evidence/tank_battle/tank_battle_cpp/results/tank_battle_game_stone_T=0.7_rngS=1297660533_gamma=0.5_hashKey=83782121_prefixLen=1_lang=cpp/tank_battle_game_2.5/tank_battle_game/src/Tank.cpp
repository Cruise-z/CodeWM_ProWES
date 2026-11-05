#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank object
 * 
 * Initializes the tank with default position and state.
 */
Tank::Tank() : x_(0), y_(0), speed_(5) {}

/**
 * @brief Moves the tank forward
 * 
 * Updates the tank's position based on its current direction
 * and speed.
 */
void Tank::move() {
    // For simplicity, we're moving the tank forward in the x-direction
    x_ += speed_;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * Creates and returns a new projectile object that will be
 * launched from the tank's current position and direction.
 * 
 * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's current position
    auto projectile = std::make_unique<Projectile>();
    // In a more complex implementation, we might set the projectile's
    // initial position and direction based on the tank's state
    return projectile;
}