#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank object
 */
Tank::Tank()
    : x_(0),
      y_(0),
      health_(100) {}

/**
 * @brief Moves the tank
 */
void Tank::move() {
    // Simple movement logic - increment x position
    x_++;
}

/**
 * @brief Fires a projectile from the tank
 * @return A unique pointer to the created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's position
    auto projectile = std::make_unique<Projectile>();
    // Set projectile position to tank's position
    // Note: In a real implementation, we would need to pass position data
    // For now, we'll just return the projectile as is
    return projectile;
}