#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 */
Projectile::Projectile() : x_(0), y_(0) {}

/**
 * @brief Moves the projectile to a new position
 * 
 * @param x The x-coordinate of the new position
 * @param y The y-coordinate of the new position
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
bool Projectile::check_collision(const class Tank& tank) const {
    // Get the tank's position
    // Note: In a real implementation, we might need a way to access tank's position
    // For now, we'll assume the tank has a method to get its position
    // Since the interface doesn't specify this, we'll use a simple point-to-point comparison
    
    // Simple collision detection: check if projectile and tank are at the same position
    // In a more sophisticated implementation, this could be distance-based or use bounding boxes
    return (x_ == tank.x_ && y_ == tank.y_);
}