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
    : x_(x), 
      y_(y), 
      target_x_(target_x), 
      target_y_(target_y), 
      speed_(5), 
      collided_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 * 
 * Updates the projectile's position based on its trajectory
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
 * @brief Check if the projectile has collided with its target
 * 
 * @return true if collision occurred
 * @return false if no collision
 */
bool Projectile::check_collision() const {
    // Collision occurs when projectile reaches target position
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