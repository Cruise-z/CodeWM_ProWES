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
 * @brief Move the tank in the specified direction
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
 * @brief Fire a projectile from the tank
 * 
 * @param dx Direction vector x component
 * @param dy Direction vector y component
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int dx, int dy)
{
    // Create a new projectile at the tank's position with the specified direction
    return new Projectile(x_, y_, dx, dy);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return int Current x coordinate
 */
int Tank::get_x() const
{
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return int Current y coordinate
 */
int Tank::get_y() const
{
    return y_;
}