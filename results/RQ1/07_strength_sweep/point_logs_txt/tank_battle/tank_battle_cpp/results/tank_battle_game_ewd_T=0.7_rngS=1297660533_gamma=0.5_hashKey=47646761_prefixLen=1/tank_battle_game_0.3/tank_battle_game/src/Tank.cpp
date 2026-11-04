#include "Tank.h"
#include "Projectile.h"
#include <utility>

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Moves the tank to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Tank::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * @return A unique pointer to the newly fired projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return A pair containing the x and y coordinates
 */
std::pair<float, float> Tank::getPosition() const {
    return std::make_pair(x_, y_);
}