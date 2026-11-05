#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x)
    , y_(y) {
}

/**
 * @brief Moves the projectile one unit to the right
 * 
 * Updates the projectile's position by moving it one unit horizontally
 * to the right.
 */
void Projectile::move() {
    x_ += 1;
}

/**
 * @brief Checks if the projectile collides with a target at given coordinates
 * 
 * @param target_x X-coordinate of the target
 * @param target_y Y-coordinate of the target
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * 
 * @return Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * 
 * @return Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}