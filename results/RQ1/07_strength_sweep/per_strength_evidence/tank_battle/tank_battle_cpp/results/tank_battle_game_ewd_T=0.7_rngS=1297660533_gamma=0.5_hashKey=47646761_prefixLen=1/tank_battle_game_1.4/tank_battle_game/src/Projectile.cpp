#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Constructs a new Projectile instance at the specified position
 * @param x The x-coordinate of the projectile's position
 * @param y The y-coordinate of the projectile's position
 */
Projectile::Projectile(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Moves the projectile by one unit in the specified direction
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if this projectile collides with a given tank
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * @return The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * @return The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}