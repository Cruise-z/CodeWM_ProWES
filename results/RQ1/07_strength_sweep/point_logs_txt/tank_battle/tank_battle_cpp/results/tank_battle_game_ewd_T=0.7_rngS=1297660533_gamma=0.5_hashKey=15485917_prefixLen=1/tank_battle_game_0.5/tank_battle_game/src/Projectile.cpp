#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * Initializes the projectile at a given position with a direction.
 * 
 * @param x Initial x position
 * @param y Initial y position
 * @param dx Directional change in x
 * @param dy Directional change in y
 */
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 * 
 * Cleans up any resources held by the projectile.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * Updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += dx_ * kMovementSpeed;
    y_ += dy_ * kMovementSpeed;
}

/**
 * @brief Check for collision with a target
 * 
 * Determines if the projectile has collided with a target at the given position.
 * 
 * @param target_x X position of the target
 * @param target_y Y position of the target
 * @return true if collision occurred
 * @return false if no collision
 */
bool Projectile::check_collision(float target_x, float target_y) const {
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    float radius_squared = kCollisionRadius * kCollisionRadius;
    
    return distance_squared <= radius_squared;
}

/**
 * @brief Get the projectile's current x position
 * 
 * @return float The x coordinate of the projectile's position
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's current y position
 * 
 * @return float The y coordinate of the projectile's position
 */
float Projectile::get_y() const {
    return y_;
}