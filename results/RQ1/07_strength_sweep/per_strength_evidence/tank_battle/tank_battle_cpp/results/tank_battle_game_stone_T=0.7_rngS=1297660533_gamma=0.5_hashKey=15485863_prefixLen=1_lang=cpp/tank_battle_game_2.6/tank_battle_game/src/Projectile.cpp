#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param vel_x The x-component of the projectile's velocity
 * @param vel_y The y-component of the projectile's velocity
 */
Projectile::Projectile(int x, int y, int vel_x, int vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/**
 * @brief Moves the projectile based on its velocity
 * 
 * Updates the projectile's position according to its velocity vector.
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Checks for collision with a tank
 * 
 * Determines if the projectile has collided with the specified tank
 * based on their positions.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    // Simple collision detection: check if projectile and tank occupy the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * 
 * @return The x-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * 
 * @return The y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}