#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile at the specified position with the given
 * velocity components.
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in the x direction
 * @param dy Velocity in the y direction
 */
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile based on its current velocity.
 * 
 * Updates the projectile's position by adding its velocity components
 * to its current coordinates.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks for collision with other game objects.
 * 
 * Determines whether the projectile has collided with any other
 * game entities (e.g., tanks, obstacles).
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For this simplified implementation, we'll assume collision
    // occurs if the projectile moves beyond a certain distance
    // In a real implementation, this would check against other game objects
    return (x_ > 100.0f || x_ < -100.0f || y_ > 100.0f || y_ < -100.0f);
}

/**
 * @brief Gets the current x coordinate of the projectile.
 * 
 * @return Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y coordinate of the projectile.
 * 
 * @return Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}