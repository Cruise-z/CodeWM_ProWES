#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at a specified position.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile forward.
 */
void Projectile::move() {
    y_ += speed_;
}

/**
 * @brief Get the current x-coordinate of the projectile.
 * 
 * @return float Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile.
 * 
 * @return float Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a target.
 * 
 * @param target_x X-coordinate of the target
 * @param target_y Y-coordinate of the target
 * @param target_radius Radius of the target
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(float target_x, float target_y, float target_radius) const {
    // Simple distance-based collision detection
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    float radius_sum = target_radius;
    return distance_squared <= (radius_sum * radius_sum);
}