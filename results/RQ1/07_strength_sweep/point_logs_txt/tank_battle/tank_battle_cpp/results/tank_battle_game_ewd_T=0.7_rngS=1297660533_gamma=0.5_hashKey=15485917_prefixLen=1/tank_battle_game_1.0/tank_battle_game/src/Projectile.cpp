#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at a specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(float x, float y) : position_{x, y} {}

/**
 * @brief Move the projectile forward
 * 
 * This method updates the projectile's position based on its current velocity.
 */
void Projectile::move() {
    position_.y += velocity_;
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
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(float target_x, float target_y) const {
    const float collision_distance = 1.0f;  // Define a simple collision threshold
    
    float dx = position_.x - target_x;
    float dy = position_.y - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    return distance_squared <= collision_distance * collision_distance;
}