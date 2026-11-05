#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param new_x The new x-coordinate
 * @param new_y The new y-coordinate
 */
void Projectile::move(float new_x, float new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple point-to-point collision detection
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}