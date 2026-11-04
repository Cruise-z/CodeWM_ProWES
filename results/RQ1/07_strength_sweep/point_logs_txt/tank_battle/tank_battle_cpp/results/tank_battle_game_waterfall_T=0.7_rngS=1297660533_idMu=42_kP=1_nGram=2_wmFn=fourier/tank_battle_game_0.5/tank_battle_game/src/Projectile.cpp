#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile at the specified position with the given
 * velocity vector.
 * 
 * @param x Initial x position
 * @param y Initial y position
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy), active_(true) {}

/**
 * @brief Moves the projectile based on its velocity.
 * 
 * Updates the projectile's position according to its current velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks for collisions with other game objects.
 * 
 * Determines if the projectile has collided with any obstacles or targets.
 * 
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // In a more complex implementation, this would check against
    // obstacles, targets, or boundaries. For now, we'll assume no collision.
    return false;
}

/**
 * @brief Gets the current x position of the projectile.
 * 
 * @return Current x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y position of the projectile.
 * 
 * @return Current y coordinate
 */
int Projectile::get_y() const {
    return y_;
}