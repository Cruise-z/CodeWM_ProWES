#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at origin (0, 0)
 */
Projectile::Projectile() : position_{0, 0} {}

/**
 * @brief Move the projectile to a new position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position The current position
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with a given position
 * 
 * @param pos The position to check collision against
 * @return true If there is a collision
 * @return false If there is no collision
 */
bool Projectile::check_collision(const Position& pos) const {
    return (position_.x == pos.x && position_.y == pos.y);
}