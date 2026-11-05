#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at origin (0, 0)
 */
Projectile::Projectile() : x_(0), y_(0) {}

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
 * @brief Move the projectile one step forward
 * 
 * The projectile moves upward by default (y increases)
 */
void Projectile::move() {
    y_++; // Move upward by increasing y-coordinate
}

/**
 * @brief Get the current x position of the projectile
 * 
 * @return int Current x position
 */
int Projectile::get_position_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the projectile
 * 
 * @return int Current y position
 */
int Projectile::get_position_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_position_x() && y_ == tank.get_position_y());
}