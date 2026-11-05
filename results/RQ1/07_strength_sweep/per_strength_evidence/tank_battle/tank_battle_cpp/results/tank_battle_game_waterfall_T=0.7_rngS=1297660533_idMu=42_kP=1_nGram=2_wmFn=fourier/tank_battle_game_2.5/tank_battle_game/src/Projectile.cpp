#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate of the projectile
 * @param y Initial y coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Move the projectile forward by one unit
 * 
 * Updates the projectile's position based on its current trajectory
 */
void Projectile::move() {
    // Move the projectile one unit forward in the x-direction
    x_ += 1;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other Pointer to another projectile to check against
 * @return true if the projectiles are at the same position
 * @return false if the projectiles are at different positions
 */
bool Projectile::check_collision(const Projectile* other) const {
    if (other == nullptr) {
        return false;
    }
    
    // Collision occurs when both projectiles are at the same position
    return (x_ == other->x_) && (y_ == other->y_);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int Current x coordinate
 */
int Projectile::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int Current y coordinate
 */
int Projectile::getY() const {
    return y_;
}