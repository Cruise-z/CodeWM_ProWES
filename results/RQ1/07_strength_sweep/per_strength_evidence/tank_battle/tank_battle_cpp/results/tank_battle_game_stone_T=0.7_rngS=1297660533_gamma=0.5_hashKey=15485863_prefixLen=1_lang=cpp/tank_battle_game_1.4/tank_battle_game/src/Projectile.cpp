#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 */
Projectile::Projectile() : x_(0), y_(0) {}

/**
 * @brief Moves the projectile to a new position
 * 
 * @param x The x coordinate to move to
 * @param y The y coordinate to move to
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Checks if this projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Get tank's position
    // Note: In a real implementation, we might need a method to get tank position
    // For now, assuming we have access to tank's private members or a getter
    // Since we can't directly access tank's private members, we'll assume
    // the collision check is based on position equality for simplicity
    // In a more complex scenario, we'd need proper tank position access
    
    // Simple point-to-point collision detection
    return (x_ == tank.x_ && y_ == tank.y_);
}