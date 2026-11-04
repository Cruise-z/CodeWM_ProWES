#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position and velocity.
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param dx X-component of the projectile's velocity
 * @param dy Y-component of the projectile's velocity
 */
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile based on its velocity.
 * 
 * Updates the projectile's position by adding its velocity components
 * to its current coordinates.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks for collision with a tank.
 * 
 * Determines if this projectile has collided with the specified tank
 * based on their positions and assumed collision radii.
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision detected, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Calculate distance between projectile and tank centers
    float dx = x_ - tank.get_x();
    float dy = y_ - tank.get_y();
    float distance_squared = dx * dx + dy * dy;
    
    // Assume collision radius of 1.0f for both projectile and tank
    float collision_radius_sum = 1.0f + 1.0f;
    float collision_distance_squared = collision_radius_sum * collision_radius_sum;
    
    return distance_squared <= collision_distance_squared;
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Gets the x-component of the projectile's velocity.
 * 
 * @return X-component of velocity
 */
float Projectile::get_dx() const {
    return dx_;
}

/**
 * @brief Gets the y-component of the projectile's velocity.
 * 
 * @return Y-component of velocity
 */
float Projectile::get_dy() const {
    return dy_;
}