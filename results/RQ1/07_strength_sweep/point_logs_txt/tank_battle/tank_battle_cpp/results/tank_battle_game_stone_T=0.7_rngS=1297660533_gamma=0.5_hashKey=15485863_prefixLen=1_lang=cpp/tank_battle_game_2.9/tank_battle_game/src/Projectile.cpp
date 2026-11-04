#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Constructs a new Projectile instance
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param dx Direction vector x-component
 * @param dy Direction vector y-component
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile according to its direction vector
 * 
 * Updates the projectile's position based on its velocity vector.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks for collision with a tank
 * 
 * Determines if the projectile has collided with the given tank
 * based on their positions.
 * 
 * @param tank Reference to the tank to check collision against
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile
 * 
 * @return Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile
 * 
 * @return Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}