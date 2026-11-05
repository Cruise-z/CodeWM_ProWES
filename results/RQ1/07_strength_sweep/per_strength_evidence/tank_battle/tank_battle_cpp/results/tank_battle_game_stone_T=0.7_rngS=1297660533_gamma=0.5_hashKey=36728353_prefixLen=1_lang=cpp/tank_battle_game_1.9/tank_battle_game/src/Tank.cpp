#include "Tank.h"
#include "Projectile.h"

Tank::Tank(int x, int y)
    : x_(x),
      y_(y)
{
}

void Tank::move(int dx, int dy)
{
    x_ += dx;
    y_ += dy;
}

Projectile* Tank::fire(int dx, int dy)
{
    // Create a new projectile at the tank's position with the specified direction
    return new Projectile(x_, y_, dx, dy);
}

int Tank::get_x() const
{
    return x_;
}

int Tank::get_y() const
{
    return y_;
}