#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Change in x coordinate per move
 * @param dy Change in y coordinate per move
 */
Projectile::Projectile(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy)
{
}

/**
 * @brief Move the projectile by its velocity vector
 */
void Projectile::move()
{
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const class Tank& tank) const
{
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return int The x coordinate
 */
int Projectile::get_x() const
{
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return int The y coordinate
 */
int Projectile::get_y() const
{
    return y_;
}