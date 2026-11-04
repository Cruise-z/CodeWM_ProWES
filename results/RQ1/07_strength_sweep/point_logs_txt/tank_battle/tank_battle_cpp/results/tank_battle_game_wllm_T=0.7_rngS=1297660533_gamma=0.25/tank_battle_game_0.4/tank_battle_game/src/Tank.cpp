#include "Tank.h"
#include "Projectile.h"
#include <memory>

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
 * @param new_x The new x-coordinate
 * @param new_y The new y-coordinate
 */
void Tank::move(float new_x, float new_y) {
    x_ = new_x;
    y_ = new_y;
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
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate
 */
float Tank::get_y() const {
    return y_;
}