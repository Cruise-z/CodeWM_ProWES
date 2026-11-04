#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 * @param direction_x The x-component of the projectile's direction.
 * @param direction_y The y-component of the projectile's direction.
 */
Projectile::Projectile(int x, int y, int direction_x, int direction_y) 
    : x_(x), y_(y), direction_x_(direction_x), direction_y_(direction_y) {}

/**
 * @brief Moves the projectile according to its direction.
 * 
 * Updates the projectile's position based on its velocity vector.
 */
void Projectile::move() {
    x_ += direction_x_;
    y_ += direction_y_;
}

/**
 * @brief Checks for collision with another game entity.
 * 
 * Determines whether this projectile has collided with the specified tank.
 * 
 * @param other The tank to check collision against.
 * @return true if a collision occurs, false otherwise.
 */
bool Projectile::check_collision(const Tank& other) const {
    return (x_ == other.get_x() && y_ == other.get_y());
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