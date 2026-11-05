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
 * Assumes upward movement by default (y increases)
 */
void Projectile::move() {
    y_++; // Move upward by increasing y-coordinate
}

/**
 * @brief Get the current x position of the projectile
 * 
 * @return int The x coordinate
 */
int Projectile::get_position_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the projectile
 * 
 * @return int The y coordinate
 */
int Projectile::get_position_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a target at given position
 * 
 * @param target_x The x coordinate of the target
 * @param target_y The y coordinate of the target
 * @return true if collision occurs
 * @return false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}