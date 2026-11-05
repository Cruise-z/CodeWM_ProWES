#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at the specified position.
 * 
 * @param x The initial x coordinate
 * @param y The initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one unit forward.
 * 
 * The projectile moves upward (increasing y coordinate) by one unit each time this method is called.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return A struct containing the x and y coordinates
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a given position.
 * 
 * @param x The x coordinate to check against
 * @param y The y coordinate to check against
 * @return true if the projectile's current position matches the given coordinates
 * @return false otherwise
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.x == x && position_.y == y);
}