#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x The initial x coordinate
 * @param y The initial y coordinate
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step forward
 * 
 * The projectile moves in its current direction (assumed to be along x-axis)
 */
void Projectile::move() {
    x_ += 1;  // Move one unit along x-axis
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int The x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int The y coordinate
 */
int Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a target at given coordinates
 * 
 * @param target_x The x coordinate of the target
 * @param target_y The y coordinate of the target
 * @return true if collision occurs
 * @return false if no collision
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}