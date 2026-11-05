#include "Tank.h"
#include "Projectile.h"
#include <cmath>

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(float x, float y)
    : x_(x), y_(y) {}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate of the tank
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate of the tank
 */
float Tank::get_y() const {
    return y_;
}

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
 * @brief Fires a projectile from the tank's current position.
 * 
 * @param target_x The target x-coordinate for the projectile
 * @param target_y The target y-coordinate for the projectile
 * @return A unique pointer to the fired projectile
 */
std::unique_ptr<Projectile> Tank::fire(float target_x, float target_y) {
    return std::make_unique<Projectile>(x_, y_, target_x, target_y);
}