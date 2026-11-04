#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Moves the projectile by a given offset.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if the projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than or equal to 1.0 unit
    // This is a simple collision model - in a real game this would be more sophisticated
    const float collision_threshold_squared = 1.0f * 1.0f;
    
    return distance_squared <= collision_threshold_squared;
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}