#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Move the projectile to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Projectile::move(float x, float y) {
    x_ = x;
    y_ = y;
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

/**
 * @brief Get the current position of the projectile
 * 
 * @return float X coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return float Y coordinate
 */
float Projectile::get_y() const {
    return y_;
}