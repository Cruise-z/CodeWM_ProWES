#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at the specified position
 * @param x The x-coordinate of the projectile's initial position
 * @param y The y-coordinate of the projectile's initial position
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Moves the projectile by the specified offset
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if this projectile collides with a given tank
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    // Simple collision detection: check if projectile is at the same position as tank
    // In a real game, this might be more sophisticated (e.g., radius-based collision)
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}