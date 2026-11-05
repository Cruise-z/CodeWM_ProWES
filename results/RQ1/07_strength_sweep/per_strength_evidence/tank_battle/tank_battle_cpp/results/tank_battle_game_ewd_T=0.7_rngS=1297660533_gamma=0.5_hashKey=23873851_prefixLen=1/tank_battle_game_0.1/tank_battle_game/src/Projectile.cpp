#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the projectile one step forward
 * 
 * This method moves the projectile in its current direction by one unit.
 */
void Projectile::move() {
    // For simplicity, we'll move the projectile one unit to the right
    // In a real implementation, this might involve velocity and direction
    x_++;
}

/**
 * @brief Check if the projectile collides with a given position
 * 
 * @param x X coordinate to check collision against
 * @param y Y coordinate to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int Current x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int Current y coordinate
 */
int Projectile::get_y() const {
    return y_;
}