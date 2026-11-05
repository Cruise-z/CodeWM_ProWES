#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the projectile one unit in the specified direction.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if the projectile collides with a given position.
 * 
 * @param x The x-coordinate to check against
 * @param y The y-coordinate to check against
 * @return true if the projectile is at the specified position, false otherwise
 */
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}