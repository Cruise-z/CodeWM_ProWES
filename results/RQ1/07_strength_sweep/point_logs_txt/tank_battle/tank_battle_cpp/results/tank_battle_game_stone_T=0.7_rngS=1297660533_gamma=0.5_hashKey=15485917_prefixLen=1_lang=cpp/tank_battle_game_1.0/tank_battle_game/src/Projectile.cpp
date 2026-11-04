#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Projectile object.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 * @param vel_x Velocity in x direction
 * @param vel_y Velocity in y direction
 */
Projectile::Projectile(int x, int y, int vel_x, int vel_y) 
    : position_(x, y), velocity_(vel_x, vel_y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity.
 * 
 * Updates the projectile's position according to its current velocity.
 */
void Projectile::move() {
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target.
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.first == target_x && position_.second == target_y);
}