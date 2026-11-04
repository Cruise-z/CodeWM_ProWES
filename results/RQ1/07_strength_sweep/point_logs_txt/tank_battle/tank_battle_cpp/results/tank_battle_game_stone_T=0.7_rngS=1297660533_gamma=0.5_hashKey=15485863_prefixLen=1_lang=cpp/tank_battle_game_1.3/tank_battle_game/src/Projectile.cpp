#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param start_x The initial x-coordinate of the projectile
 * @param start_y The initial y-coordinate of the projectile
 * @param target_x The target x-coordinate for the projectile
 * @param target_y The target y-coordinate for the projectile
 */
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : x_(start_x), 
      y_(start_y), 
      target_x_(target_x), 
      target_y_(target_y) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 * 
 * This method updates the projectile's position based on its movement logic
 */
void Projectile::move() {
    // Simple linear movement towards target
    // In a real implementation, this would involve more sophisticated movement
    if (x_ < target_x_) {
        x_ += SPEED_;
    } else if (x_ > target_x_) {
        x_ -= SPEED_;
    }
    
    if (y_ < target_y_) {
        y_ += SPEED_;
    } else if (y_ > target_y_) {
        y_ -= SPEED_;
    }
}

/**
 * @brief Check if the projectile collides with a target entity
 * 
 * @param target_x The x-coordinate of the target entity
 * @param target_y The y-coordinate of the target entity
 * @return true If the projectile and target are at the same position
 * @return false If the projectile and target are at different positions
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}