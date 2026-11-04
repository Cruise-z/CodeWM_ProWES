#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one unit forward
 * 
 * The projectile moves upward (increasing y coordinate) by one unit each time this is called.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position Current position of the projectile
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a given position
 * 
 * @param x X coordinate to check collision against
 * @param y Y coordinate to check collision against
 * @return true If the projectile's current position matches the given coordinates
 * @return false If the projectile's current position does not match the given coordinates
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.x == x && position_.y == y);
}