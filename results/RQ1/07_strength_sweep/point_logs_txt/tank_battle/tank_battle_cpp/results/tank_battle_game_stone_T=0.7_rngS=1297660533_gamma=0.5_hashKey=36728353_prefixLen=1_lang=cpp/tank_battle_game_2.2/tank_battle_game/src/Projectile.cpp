#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param start_x The starting x coordinate
 * @param start_y The starting y coordinate
 * @param target_x The target x coordinate
 * @param target_y The target y coordinate
 */
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : x_(start_x),
      y_(start_y),
      target_x_(target_x),
      target_y_(target_y),
      speed_(5) {}  // Default speed set to 5 pixels per move

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 * 
 * Updates the projectile's position based on its trajectory.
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
 * @brief Check if the projectile has collided with a target
 * 
 * @param target_x The x coordinate of the target
 * @param target_y The y coordinate of the target
 * @return true if the projectile has reached or passed the target
 * @return false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) {
    // Collision detection: projectile is considered to have hit target
    // if it has reached or passed the target coordinates
    bool x_hit = (target_x_ <= x_ && x_ <= target_x) || (target_x_ >= x_ && x_ >= target_x);
    bool y_hit = (target_y_ <= y_ && y_ <= target_y) || (target_y_ >= y_ && y_ >= target_y);
    
    return x_hit && y_hit;
}