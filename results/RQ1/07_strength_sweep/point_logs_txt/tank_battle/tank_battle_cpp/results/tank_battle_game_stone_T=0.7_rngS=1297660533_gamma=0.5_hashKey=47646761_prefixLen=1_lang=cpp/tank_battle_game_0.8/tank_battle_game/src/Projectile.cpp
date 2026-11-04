#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {
}

/**
 * @brief Move the projectile to a new position
 * 
 * @param new_x New x-coordinate
 * @param new_y New y-coordinate
 */
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Move the projectile by a relative amount
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Projectile::move_by(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Check if this projectile collides with a given tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile and tank are at the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}