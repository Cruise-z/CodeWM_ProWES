#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Move the projectile to a new position
 * 
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other The other projectile to check against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}