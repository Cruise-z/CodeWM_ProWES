#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Direction vector x component
 * @param dy Direction vector y component
 */
Projectile::Projectile(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy)
{
}

/**
 * @brief Move the projectile according to its direction vector
 */
void Projectile::move()
{
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const class Tank& tank) const
{
    // Simple collision detection: check if projectile and tank occupy the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int Current x coordinate
 */
int Projectile::get_x() const
{
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int Current y coordinate
 */
int Projectile::get_y() const
{
    return y_;
}