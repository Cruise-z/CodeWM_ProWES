#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at origin (0, 0)
 */
Projectile::Projectile() : position_{0, 0} {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step forward
 * 
 * This method updates the projectile's position based on its current direction
 * and speed. For simplicity, we assume upward movement by default.
 */
void Projectile::move() {
    position_.y += 1; // Move upward by 1 unit
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Point Current position of the projectile
 */
Point Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with something
 * 
 * This method determines whether the projectile has hit a target or boundary.
 * For now, it returns false as no collision logic is implemented.
 * 
 * @return true If collision occurred
 * @return false If no collision occurred
 */
bool Projectile::check_collision() const {
    // For this implementation, we assume no collision occurs
    // In a real game, this would check against boundaries or targets
    return false;
}