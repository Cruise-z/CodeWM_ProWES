#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x), y_(y) {}

/**
 * @brief Move the projectile by a fixed distance
 */
void Projectile::move() {
    // Move the projectile forward in its current direction
    // For simplicity, we assume it moves horizontally to the right
    x_ += speed_;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Calculate the distance between the projectile and the tank
    float dx = x_ - tank.get_x();
    float dy = y_ - tank.get_y();
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with the square of the collision distance to avoid sqrt
    return distance_squared <= (collision_distance_ * collision_distance_);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float X coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float Y coordinate
 */
float Projectile::get_y() const {
    return y_;
}