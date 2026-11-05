#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Horizontal velocity component
 * @param dy Vertical velocity component
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current x coordinate of the projectile
 * @return Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * @return Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a target
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @param target_radius Radius of the target
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision(float target_x, float target_y, float target_radius) const {
    // Calculate distance squared between projectile and target
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Calculate sum of radii squared
    float radius_sum_squared = target_radius * target_radius;
    
    // Collision occurs if distance squared is less than or equal to sum of radii squared
    return distance_squared <= radius_sum_squared;
}