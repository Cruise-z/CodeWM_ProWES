#include "Tank.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y)
{
}

/**
 * @brief Move the tank by specified offset
 * 
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(int dx, int dy)
{
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @return Projectile A new projectile object
 */
Projectile Tank::fire() const
{
    // Create a projectile at the tank's current position with some default velocity
    return Projectile(x_, y_, 5, 0);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return int The x coordinate
 */
int Tank::get_x() const
{
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return int The y coordinate
 */
int Tank::get_y() const
{
    return y_;
}