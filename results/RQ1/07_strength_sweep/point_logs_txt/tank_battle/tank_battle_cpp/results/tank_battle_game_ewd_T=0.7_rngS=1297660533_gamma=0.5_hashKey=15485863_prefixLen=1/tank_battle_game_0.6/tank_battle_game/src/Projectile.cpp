#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 */
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param new_x The new x-coordinate.
 * @param new_y The new y-coordinate.
 */
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Checks if the projectile collides with a given position.
 * 
 * @param x The x-coordinate to check collision against.
 * @param y The y-coordinate to check collision against.
 * @return True if the projectile collides with the given position, false otherwise.
 */
bool Projectile::check_collision(int x, int y) const {
    return (x_ == x && y_ == y);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate.
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate.
 */
int Projectile::get_y() const {
    return y_;
}