#include "Projectile.h"

/**
 * @brief Construct a new Projectile object.
 * 
 * Initializes the projectile at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Move the projectile by the specified offset.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(int dx, int dy) {
    position_.first += dx;
    position_.second += dy;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return std::pair<int, int> The x and y coordinates of the projectile
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with a given position.
 * 
 * @param x The x-coordinate to check for collision
 * @param y The y-coordinate to check for collision
 * @return true if the projectile collides with the given position
 * @return false otherwise
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.first == x && position_.second == y);
}