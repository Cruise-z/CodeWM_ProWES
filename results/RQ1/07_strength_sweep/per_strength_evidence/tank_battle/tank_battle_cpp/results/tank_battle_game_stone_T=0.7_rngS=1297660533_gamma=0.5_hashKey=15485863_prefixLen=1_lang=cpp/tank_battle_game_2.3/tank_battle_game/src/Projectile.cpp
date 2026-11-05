#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at position (0, 0).
 */
Projectile::Projectile() : position_{0, 0} {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The new x-coordinate.
 * @param y The new y-coordinate.
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Checks if the projectile collides with another object.
 * 
 * @return True if there is a collision, false otherwise.
 */
bool Projectile::check_collision() const {
    // In a more complex implementation, this would check for collisions
    // with other objects in the game world
    // For now, we'll assume no collision occurs
    return false;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return A struct containing the x and y coordinates.
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}