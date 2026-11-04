#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile forward
 * 
 * This method updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += kVelocity_;
    y_ += kVelocity_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true If the projectile and tank are within collision distance
 * @return false If the projectile and tank are too far apart
 */
bool Projectile::check_collision(const Tank& tank) const {
    float tank_x = tank.get_x();
    float tank_y = tank.get_y();
    
    // Calculate Euclidean distance between projectile and tank
    float dx = x_ - tank_x;
    float dy = y_ - tank_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with squared collision radius to avoid expensive sqrt operation
    return distance_squared <= (kCollisionRadius_ * kCollisionRadius_);
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return float Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return float Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}