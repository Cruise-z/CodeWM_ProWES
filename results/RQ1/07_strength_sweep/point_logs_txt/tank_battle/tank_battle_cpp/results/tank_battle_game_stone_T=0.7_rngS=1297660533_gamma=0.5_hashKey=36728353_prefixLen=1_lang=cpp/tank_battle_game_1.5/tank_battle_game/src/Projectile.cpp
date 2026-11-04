#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param target_x Target x coordinate
 * @param target_y Target y coordinate
 */
Projectile::Projectile(int x, int y, int target_x, int target_y) 
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y), collided_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 */
void Projectile::move() {
    // Simple linear movement towards target
    // In a real implementation, this might involve velocity and time steps
    const int step_size = 10;
    
    if (x_ < target_x_) {
        x_ += step_size;
    } else if (x_ > target_x_) {
        x_ -= step_size;
    }
    
    if (y_ < target_y_) {
        y_ += step_size;
    } else if (y_ > target_y_) {
        y_ -= step_size;
    }
}

/**
 * @brief Check if the projectile has reached its target
 * 
 * @return true If projectile has reached target
 * @return false If projectile has not reached target
 */
bool Projectile::check_collision() const {
    // Collision occurs when projectile reaches target coordinates
    return (x_ == target_x_ && y_ == target_y_);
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