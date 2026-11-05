#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Constructs a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param dx Change in x-coordinate per movement step
 * @param dy Change in y-coordinate per movement step
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile by its velocity vector
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks for collision with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurred, false otherwise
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