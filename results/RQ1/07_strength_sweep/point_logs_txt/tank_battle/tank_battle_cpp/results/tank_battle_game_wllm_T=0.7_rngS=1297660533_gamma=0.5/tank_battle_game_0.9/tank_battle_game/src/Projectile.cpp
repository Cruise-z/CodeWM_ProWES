#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step forward
 * 
 * The projectile moves upward by default (positive y direction)
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Point Current position of the projectile
 */
Point Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with a given point
 * 
 * @param x X coordinate to check collision against
 * @param y Y coordinate to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.x == x && position_.y == y);
}