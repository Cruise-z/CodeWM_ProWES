#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x), y_(y), vx_(1.0f), vy_(1.0f) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile by one step
 * 
 * Updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true If the projectile and tank are close enough to collide
 * @return false If the projectile and tank are too far apart to collide
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Calculate distance between projectile and tank
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Collision occurs if distance is less than or equal to 1.0 (arbitrary threshold)
    const float collision_threshold = 1.0f;
    const float threshold_squared = collision_threshold * collision_threshold;
    
    return distance_squared <= threshold_squared;
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}