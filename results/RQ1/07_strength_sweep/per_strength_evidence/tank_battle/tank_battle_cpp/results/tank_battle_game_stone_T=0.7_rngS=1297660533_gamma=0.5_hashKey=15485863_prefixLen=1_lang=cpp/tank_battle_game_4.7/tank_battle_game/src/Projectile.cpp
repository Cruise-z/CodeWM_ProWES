#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at the specified position with velocity
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param dx The change in x-coordinate per move
 * @param dy The change in y-coordinate per move
 */
Projectile::Projectile(int x, int y, int dx, int dy)
    : x_(x), 
      y_(y),
      dx_(dx),
      dy_(dy) {
}

/**
 * @brief Moves the projectile by its velocity
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks if this projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * 
 * @return The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * 
 * @return The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}