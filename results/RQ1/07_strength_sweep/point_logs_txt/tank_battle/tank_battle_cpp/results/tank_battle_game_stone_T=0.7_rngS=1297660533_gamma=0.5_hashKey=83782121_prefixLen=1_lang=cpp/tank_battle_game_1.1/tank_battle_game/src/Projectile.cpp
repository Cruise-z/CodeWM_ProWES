#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at a given position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step forward
 * 
 * The projectile moves upward (increasing y coordinate) by one unit each time
 * this function is called.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position Current position of the projectile
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @return true If the projectile's current position matches the target position
 * @return false If the projectile's current position does not match the target position
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}