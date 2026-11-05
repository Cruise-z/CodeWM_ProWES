#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank one unit in the specified direction.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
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
 * @return The x-coordinate of the tank
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate of the tank
 */
int Tank::get_y() const {
    return y_;
}