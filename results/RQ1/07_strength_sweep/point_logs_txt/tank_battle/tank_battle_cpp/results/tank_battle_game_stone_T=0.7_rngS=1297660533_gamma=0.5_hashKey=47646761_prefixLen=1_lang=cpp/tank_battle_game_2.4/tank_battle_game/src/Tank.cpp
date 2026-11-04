#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object
 */
Tank::Tank() : active_(true) {}

/**
 * @brief Moves the tank
 */
void Tank::move() {
    // Tank movement logic would go here
    // For now, we'll just keep it active
}

/**
 * @brief Fires a projectile from the tank
 * @return Pointer to the created projectile
 */
Projectile* Tank::fire() {
    if (!active_) {
        return nullptr;
    }
    
    // Create and return a new projectile
    return new Projectile();
}

/**
 * @brief Checks if the tank is active
 * @return true if tank is active, false otherwise
 */
bool Tank::is_active() const {
    return active_;
}