#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_(0), 
      y_(0) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if the projectile collides with a tank
 * @param tank The tank to check collision against
 * @return True if collision occurs, false otherwise
 */
bool Projectile::checkCollision(const Tank& tank) const {
    return (x_ == tank.getX() && y_ == tank.getY());
}

/**
 * @brief Get the current x position of the projectile
 * @return The x position
 */
int Projectile::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the projectile
 * @return The y position
 */
int Projectile::getY() const {
    return y_;
}

/**
 * @brief Set the position of the projectile
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Projectile::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}