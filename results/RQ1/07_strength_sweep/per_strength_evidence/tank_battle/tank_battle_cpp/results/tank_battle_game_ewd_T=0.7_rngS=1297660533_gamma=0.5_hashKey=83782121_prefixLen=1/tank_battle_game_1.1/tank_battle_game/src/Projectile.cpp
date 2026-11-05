#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Projectile object at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() {}

/**
 * @brief Move the projectile forward.
 * 
 * This method updates the projectile's position, typically moving it upward
 * by one unit each time it's called.
 */
void Projectile::move() {
    y_ += 1;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return A pair representing the projectile's current (x, y) coordinates
 */
std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}

/**
 * @brief Check if the projectile has collided with a given point.
 * 
 * @param x The x-coordinate to check against
 * @param y The y-coordinate to check against
 * @return true if the projectile's current position matches the given coordinates
 * @return false otherwise
 */
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}