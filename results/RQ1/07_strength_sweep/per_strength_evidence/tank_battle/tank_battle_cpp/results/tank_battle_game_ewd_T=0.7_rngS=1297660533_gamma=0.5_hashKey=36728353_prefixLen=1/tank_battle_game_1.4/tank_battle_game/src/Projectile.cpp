#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 * @param target_x Target X coordinate
 * @param target_y Target Y coordinate
 * @param speed Movement speed (default: 1)
 */
Projectile::Projectile(int x, int y, int target_x, int target_y, int speed) 
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y), speed_(speed) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile along its trajectory
 * 
 * Updates the projectile's position based on its target and speed.
 */
void Projectile::move() {
    // Simple linear movement towards target
    if (x_ < target_x_) {
        x_ += speed_;
    } else if (x_ > target_x_) {
        x_ -= speed_;
    }
    
    if (y_ < target_y_) {
        y_ += speed_;
    } else if (y_ > target_y_) {
        y_ -= speed_;
    }
}

/**
 * @brief Check if the projectile has reached its target
 * 
 * @param target_x Target X coordinate to check against
 * @param target_y Target Y coordinate to check against
 * @return true if projectile has reached the target
 * @return false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}

/**
 * @brief Get the current X coordinate of the projectile
 * 
 * @return int Current X coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current Y coordinate of the projectile
 * 
 * @return int Current Y coordinate
 */
int Projectile::get_y() const {
    return y_;
}