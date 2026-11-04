#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param start_x Initial x coordinate
 * @param start_y Initial y coordinate
 * @param target_x Target x coordinate
 * @param target_y Target y coordinate
 */
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : position_{start_x, start_y} {
    // Calculate direction vector
    dx_ = target_x - start_x;
    dy_ = target_y - start_y;
    
    // Normalize direction vector to unit length
    int distance = abs(dx_) + abs(dy_);
    if (distance > 0) {
        dx_ = (dx_ * SPEED) / distance;
        dy_ = (dy_ * SPEED) / distance;
    }
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile along its trajectory
 * 
 * Updates the projectile's position based on its movement vector.
 */
void Projectile::move() {
    position_.x += dx_;
    position_.y += dy_;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position represented as a struct with x and y coordinates
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with a target point
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    // Simple collision detection: check if projectile is at or very close to target
    const int TOLERANCE = 2;
    return (abs(position_.x - target_x) <= TOLERANCE && 
            abs(position_.y - target_y) <= TOLERANCE);
}