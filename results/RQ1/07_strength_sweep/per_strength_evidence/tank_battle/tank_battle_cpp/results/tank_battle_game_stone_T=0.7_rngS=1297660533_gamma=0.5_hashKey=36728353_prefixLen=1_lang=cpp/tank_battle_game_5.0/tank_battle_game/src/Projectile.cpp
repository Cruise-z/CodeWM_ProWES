#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at the specified position with velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity
 * 
 * This method updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if the projectile collides with a given position
 * 
 * @param x X coordinate to check for collision
 * @param y Y coordinate to check for collision
 * @return true if the projectile collides with the given position
 * @return false if the projectile does not collide with the given position
 */
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int The x coordinate
 */
int Projectile::x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int The y coordinate
 */
int Projectile::y() const {
    return y_;
}