#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 */
Projectile::Projectile() : active_(true) {}

/**
 * @brief Moves the projectile
 */
void Projectile::move() {
    // Projectile movement logic would go here
    // For now, we'll just keep it active
}

/**
 * @brief Checks for collision with target
 */
void Projectile::check_collision() {
    // Collision detection logic would go here
    // For now, we'll just deactivate the projectile
    active_ = false;
}

/**
 * @brief Checks if the projectile is active
 * @return true if projectile is active, false otherwise
 */
bool Projectile::is_active() const {
    return active_;
}